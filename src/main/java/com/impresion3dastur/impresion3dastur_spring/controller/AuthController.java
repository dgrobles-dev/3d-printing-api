package com.impresion3dastur.impresion3dastur_spring.controller;

import com.impresion3dastur.impresion3dastur_spring.dto.auth.LoginDTO;
import com.impresion3dastur.impresion3dastur_spring.dto.auth.LoginRespuestaDTO;
import com.impresion3dastur.impresion3dastur_spring.dto.auth.RegistroDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Cliente;
import com.impresion3dastur.impresion3dastur_spring.model.NombreRol;
import com.impresion3dastur.impresion3dastur_spring.model.Rol;
import com.impresion3dastur.impresion3dastur_spring.model.Usuario;
import com.impresion3dastur.impresion3dastur_spring.repository.ClienteRepository;
import com.impresion3dastur.impresion3dastur_spring.repository.RolRepository;
import com.impresion3dastur.impresion3dastur_spring.repository.UsuarioRepository;
import com.impresion3dastur.impresion3dastur_spring.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    // ----------------------------------------------------------------------
    // LOGIN
    // ----------------------------------------------------------------------
    @PostMapping("/login")
    public ResponseEntity<LoginRespuestaDTO> authenticateUser(@RequestBody LoginDTO loginDTO){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDTO.getEmail(), loginDTO.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = tokenProvider.generateToken(authentication);

        Usuario usuario = usuarioRepository.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado al loguear."));

        // Usa getIdUsuario() según tu modelo
        Long userId = usuario.getIdUsuario();

        // Usa .getNombre().name() para obtener el rol como String
        String rol = usuario.getRoles().stream()
                .findFirst()
                .orElse(new Rol())
                .getNombre()
                .name();

        return new ResponseEntity<>(new LoginRespuestaDTO(token, "Bearer", rol, userId), HttpStatus.OK);
    }

    // ----------------------------------------------------------------------
    // REGISTRO DE CLIENTE
    // ----------------------------------------------------------------------
    @PostMapping("/register")
    public ResponseEntity<?> registerClient(@RequestBody RegistroDTO registroDTO){

        // 1. Verificar si el email ya existe en la tabla Usuario
        if(usuarioRepository.existsByEmail(registroDTO.getEmail())){
            return new ResponseEntity<>("El email ya está en uso.", HttpStatus.BAD_REQUEST);
        }

        // 2. Obtener el rol ROLE_CLIENTE
        Optional<Rol> rolOpt = rolRepository.findByNombre(NombreRol.ROLE_CLIENTE);

        if (!rolOpt.isPresent()) {
            return new ResponseEntity<>("El rol ROLE_CLIENTE no existe en la BD. Por favor, inicializa los roles.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        Rol rolCliente = rolOpt.get();

        // 3. Crear y guardar la entidad CLIENTE (datos personales)
        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setNombre(registroDTO.getNombre());
        nuevoCliente.setApellido(registroDTO.getApellido()); // Usa 'apellido' singular
        nuevoCliente.setTelefono(registroDTO.getTelefono());
        nuevoCliente.setDireccion(registroDTO.getDireccion());
        nuevoCliente.setEmail(registroDTO.getEmail()); // Asigna el email a Cliente

        // Si tu modelo Cliente tiene setNif(), se incluye.
        // nuevoCliente.setNif(registroDTO.getNif());

        Cliente clienteGuardado = clienteRepository.save(nuevoCliente);

        // 4. Crear y guardar la entidad USUARIO (credenciales y roles)
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setEmail(registroDTO.getEmail());
        nuevoUsuario.setPassword(passwordEncoder.encode(registroDTO.getPassword()));
        nuevoUsuario.setRoles(Collections.singleton(rolCliente));

        // Vinculamos el Usuario al Cliente guardado
        nuevoUsuario.setCliente(clienteGuardado);

        usuarioRepository.save(nuevoUsuario);

        return new ResponseEntity<>("Usuario cliente registrado con éxito.", HttpStatus.CREATED);
    }
}