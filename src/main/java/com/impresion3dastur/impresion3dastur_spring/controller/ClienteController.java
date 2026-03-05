package com.impresion3dastur.impresion3dastur_spring.controller;

import com.impresion3dastur.impresion3dastur_spring.dto.ClienteDTO;
import com.impresion3dastur.impresion3dastur_spring.model.HistorialCliente;
import com.impresion3dastur.impresion3dastur_spring.service.ClienteService;
import com.impresion3dastur.impresion3dastur_spring.service.HistorialClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;
    private final HistorialClienteService historialClienteService;

    // --- LÓGICA DE SEGURIDAD SPEL (CONSTANTES) ---
    private static final String GESTOR_OR_OWNER = "hasRole('ROLE_GESTOR') or (hasRole('ROLE_CLIENTE') and @clienteService.obtenerClienteIdDeUsuarioActual() == #id)";
    private static final String ONLY_GESTOR = "hasRole('ROLE_GESTOR')";
    // --- FIN LÓGICA DE SEGURIDAD ---

    @Autowired
    public ClienteController(ClienteService clienteService, HistorialClienteService historialClienteService) {
        this.clienteService = clienteService;
        this.historialClienteService = historialClienteService;
    }

    /** Obtiene todos los clientes. (SOLO ACCESIBLE PARA GESTORES) */
    @GetMapping
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<ClienteDTO>> obtenerTodosLosClientes() {
        List<ClienteDTO> clientes = clienteService.obtenerTodosLosClientes();
        return ResponseEntity.ok(clientes);
    }

    /** Obtiene el cliente asociado al usuario actualmente logueado. (Solo CLIENTE) */
    @GetMapping("/me")
    @PreAuthorize("hasRole('ROLE_CLIENTE')")
    public ResponseEntity<ClienteDTO> obtenerClienteActual() {
        // Método que existía el error: CORREGIDO
        ClienteDTO clienteDTO = clienteService.obtenerClienteDelUsuarioActual();
        return ResponseEntity.ok(clienteDTO);
    }

    /** Obtiene un cliente por su ID. (Gestor o Cliente dueño) */
    @GetMapping("/{id}")
    @PreAuthorize(GESTOR_OR_OWNER)
    public ResponseEntity<ClienteDTO> obtenerClientePorId(@PathVariable Long id) {
        ClienteDTO clienteDTO = clienteService.obtenerClientePorId(id);
        return ResponseEntity.ok(clienteDTO);
    }

    /** Obtiene el historial de acciones para un cliente específico. (Gestor o Cliente dueño) */
    @GetMapping("/{id}/historial")
    @PreAuthorize(GESTOR_OR_OWNER)
    public ResponseEntity<List<HistorialCliente>> obtenerHistorialCliente(@PathVariable Long id) {
        List<HistorialCliente> historial = historialClienteService.obtenerHistorialPorClienteId(id);
        return ResponseEntity.ok(historial);
    }

    /** Crea un cliente. (SOLO GESTORES) */
    @PostMapping
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<ClienteDTO> crearCliente(@RequestBody ClienteDTO clienteDTO) {
        ClienteDTO nuevoClienteDTO = clienteService.crearCliente(clienteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoClienteDTO);
    }

    /** Actualiza un cliente por ID. (Gestor o Cliente dueño) */
    @PutMapping("/{id}")
    @PreAuthorize(GESTOR_OR_OWNER)
    public ResponseEntity<ClienteDTO> actualizarCliente(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {
        ClienteDTO clienteActualizadoDTO = clienteService.actualizarCliente(id, clienteDTO);
        return ResponseEntity.ok(clienteActualizadoDTO);
    }

    /** Elimina un cliente por ID. (SOLO GESTORES) */
    @DeleteMapping("/{id}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }


    // --- Métodos de Búsqueda Masiva (SOLO GESTORES) ---

    @GetMapping("/email/{email}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<ClienteDTO> obtenerClientePorEmail(@PathVariable String email) {
        ClienteDTO clienteDTO = clienteService.obtenerClientePorEmail(email);
        return ResponseEntity.ok(clienteDTO);
    }

    @GetMapping("/nombre/{nombre}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<ClienteDTO>> obtenerClientesPorNombre(@PathVariable String nombre) {
        List<ClienteDTO> clientes = clienteService.obtenerClientesPorNombre(nombre);
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/nombre/insensible/{nombre}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<ClienteDTO>> obtenerClientesPorNombreIgnoreCase(@PathVariable String nombre) {
        List<ClienteDTO> clientes = clienteService.obtenerClientesPorNombreIgnoreCase(nombre);
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/ordenar/apellido")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<ClienteDTO>> obtenerClientesOrdenadosPorApellido() {
        List<ClienteDTO> clientes = clienteService.obtenerClientesOrdenadosPorApellido();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/contar/nombre/{nombre}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<Long> contarClientesPorNombre(@PathVariable String nombre) {
        Long count = clienteService.contarClientesPorNombre(nombre);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/buscar")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<ClienteDTO>> buscarClientesPorNombreApellidoOEmail(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String apellido,
            @RequestParam(required = false) String email) {
        List<ClienteDTO> clientes = clienteService.buscarClientesPorNombreApellidoOEmail(nombre, apellido, email);
        return ResponseEntity.ok(clientes);
    }
}