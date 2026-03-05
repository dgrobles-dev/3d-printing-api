package com.impresion3dastur.impresion3dastur_spring.service;

import com.impresion3dastur.impresion3dastur_spring.dto.ClienteDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Cliente;
import com.impresion3dastur.impresion3dastur_spring.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.context.SecurityContextHolder; // Import necesario
import org.springframework.security.core.Authentication; // Import necesario

import javax.validation.Validator;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service("clienteService") // Importante: Nombre del bean para el SPEL
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final HistorialClienteService historialClienteService;

    @Autowired
    public ClienteService(ClienteRepository clienteRepository, Validator validator, HistorialClienteService historialClienteService) {
        this.clienteRepository = clienteRepository;
        this.historialClienteService = historialClienteService;
    }

    // ====================================================================
    // 🛡️ IMPLEMENTACIÓN DE MÉTODOS DE SEGURIDAD SPEL (NUEVOS)
    // ====================================================================

    /**
     * Obtiene el email del usuario logueado.
     * @return El email del usuario.
     */
    private String obtenerEmailDeUsuarioActual() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no autenticado.");
        }
        // Asume que el Principal (UserDetails) contiene el email o que getPrincipal() devuelve el email.
        return authentication.getName();
    }

    /**
     * Devuelve el ID del cliente asociado al usuario logueado.
     * CRUCIAL para las reglas de seguridad SPEL (@clienteService...)
     */
    @Transactional(readOnly = true)
    public Long obtenerClienteIdDeUsuarioActual() {
        String email = obtenerEmailDeUsuarioActual();
        Cliente cliente = clienteRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no asociado al usuario actual."));
        return cliente.getIdCliente();
    }

    /**
     * Obtiene el DTO del cliente asociado al usuario que está logueado actualmente.
     * Usado para el endpoint /clientes/me
     */
    @Transactional(readOnly = true)
    public ClienteDTO obtenerClienteDelUsuarioActual() {
        String email = obtenerEmailDeUsuarioActual();
        Cliente cliente = clienteRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no asociado al usuario actual."));
        return new ClienteDTO(cliente);
    }

    // ====================================================================
    // MÉTODOS EXISTENTES / MODIFICADOS
    // ====================================================================

    @Transactional(readOnly = true)
    public List<ClienteDTO> obtenerTodosLosClientes() {
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream()
                .map(ClienteDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClienteDTO obtenerClientePorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " + id));
        return new ClienteDTO(cliente);
    }

    @Transactional
    public ClienteDTO crearCliente(ClienteDTO clienteDTO) {
        Cliente cliente = clienteDTO.toEntity();
        Cliente clienteGuardado = clienteRepository.save(cliente);
        historialClienteService.registrarAccion(clienteGuardado.getIdCliente(), "Cliente creado");
        return new ClienteDTO(clienteGuardado);
    }

    @Transactional
    public ClienteDTO actualizarCliente(Long id, ClienteDTO clienteDTO) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " + id));

        clienteExistente.setNombre(clienteDTO.getNombre());
        clienteExistente.setApellido(clienteDTO.getApellido());
        clienteExistente.setEmail(clienteDTO.getEmail());
        clienteExistente.setTelefono(clienteDTO.getTelefono());
        clienteExistente.setDireccion(clienteDTO.getDireccion());

        Cliente clienteActualizado = clienteRepository.save(clienteExistente);
        historialClienteService.registrarAccion(clienteActualizado.getIdCliente(), "Cliente actualizado");
        return new ClienteDTO(clienteActualizado);
    }

    @Transactional
    public void eliminarCliente(Long id) {
        Cliente clienteAEliminar = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " + id));
        historialClienteService.registrarAccion(clienteAEliminar.getIdCliente(), "Cliente eliminado");
        clienteRepository.delete(clienteAEliminar);
    }

    @Transactional(readOnly = true)
    public ClienteDTO obtenerClientePorEmail(String email) {
        Cliente cliente = clienteRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con email: " + email));
        return new ClienteDTO(cliente);
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> obtenerClientesPorNombre(String nombre) {
        List<Cliente> clientes = clienteRepository.findByNombre(nombre);
        return clientes.stream()
                .map(ClienteDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> obtenerClientesPorNombreIgnoreCase(String nombre) {
        List<Cliente> clientes = clienteRepository.findByNombreContainingIgnoreCase(nombre);
        return clientes.stream()
                .map(ClienteDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> obtenerClientesOrdenadosPorApellido() {
        List<Cliente> clientes = clienteRepository.findAllByOrderByApellidoAsc();
        return clientes.stream()
                .map(ClienteDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Long contarClientesPorNombre(String nombre) {
        return clienteRepository.countByNombre(nombre);
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> buscarClientesPorNombreApellidoOEmail(String nombre, String apellido, String email) {
        List<Cliente> clientes = clienteRepository.findByNombreApellidoOrEmail(nombre, apellido, email);
        return clientes.stream()
                .map(ClienteDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> obtenerClientesFiltradosComplicado(String nombreContenido, LocalDate fechaLimitePedido, String localidadContenido) {
        List<Cliente> clientes = clienteRepository.findClientesPorNombrePedidoFechaLocalidadOrdenadoPorCantidadPedidos(nombreContenido);
        return clientes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ClienteDTO convertToDTO(Cliente cliente) {
        return new ClienteDTO(cliente);
    }

    @Transactional(readOnly = true)
    public Cliente obtenerClienteEntidadPorEmail(String email) {
        return clienteRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Error interno al encontrar Cliente: " + email));
    }
}