package com.impresion3dastur.impresion3dastur_spring.controller;

import com.impresion3dastur.impresion3dastur_spring.dto.auth.PruebaSeguridadDTO;
import com.impresion3dastur.impresion3dastur_spring.dto.auth.LoginDTO;
import com.impresion3dastur.impresion3dastur_spring.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/test/security")
public class TestController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    // Usaremos RestTemplate para simular la petición protegida
    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/run-test")
    public ResponseEntity<PruebaSeguridadDTO> runSecurityTest() {
        PruebaSeguridadDTO resultado = new PruebaSeguridadDTO();

        // --- 1. SIMULAR LOGIN y OBTENER TOKEN ---
        try {
            LoginDTO loginDTO = new LoginDTO();
            loginDTO.setEmail("gestor@impresion3dastur.com");
            loginDTO.setPassword("demo1234");

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword())
            );

            String token = tokenProvider.generateToken(authentication);
            resultado.setToken(token);
            resultado.setMensaje("Login exitoso. Token generado.");

            // --- 2. SIMULAR ACCESO A RUTA PROTEGIDA (/api/clientes) ---

            // Creación de los headers de autorización para la prueba
            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            org.springframework.http.HttpEntity<String> entity = new org.springframework.http.HttpEntity<>(headers);

            // Intentar acceder a /api/clientes (debe funcionar)
            String urlClientes = "http://localhost:8080/api/clientes"; // Reemplaza con tu puerto si es diferente
            ResponseEntity<String> response = restTemplate.exchange(
                    urlClientes,
                    org.springframework.http.HttpMethod.GET,
                    entity,
                    String.class);

            resultado.setAccesoRutaClientes("Acceso a /api/clientes exitoso. Status: " + response.getStatusCodeValue());

        } catch (HttpClientErrorException ex) {
            resultado.setAccesoRutaClientes("Fallo de acceso a /api/clientes. Status: " + ex.getStatusCode().value() + ". Error: " + ex.getResponseBodyAsString());
        } catch (Exception e) {
            resultado.setMensaje("Error en el login o prueba: " + e.getMessage());
            resultado.setToken("N/A");
            resultado.setAccesoRutaClientes("N/A");
            return new ResponseEntity<>(resultado, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return ResponseEntity.ok(resultado);
    }
}