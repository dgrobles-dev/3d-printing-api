package com.impresion3dastur.impresion3dastur_spring.service;

import com.impresion3dastur.impresion3dastur_spring.dto.PedidoDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Pedido;
import com.impresion3dastur.impresion3dastur_spring.repository.PedidoRepository;
import com.impresion3dastur.impresion3dastur_spring.model.Cliente;
import com.impresion3dastur.impresion3dastur_spring.repository.ClienteRepository;
import com.impresion3dastur.impresion3dastur_spring.model.Tienda;
import com.impresion3dastur.impresion3dastur_spring.repository.TiendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.transaction.annotation.Transactional;

@Service("pedidoService") // Importante: Nombre del bean para el SPEL
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final TiendaRepository tiendaRepository;
    private final HistorialClienteService historialClienteService;

    @Autowired
    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, TiendaRepository tiendaRepository, HistorialClienteService historialClienteService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.tiendaRepository = tiendaRepository;
        this.historialClienteService = historialClienteService;
    }

    // ====================================================================
    // 🛡️ IMPLEMENTACIÓN DE MÉTODOS DE SEGURIDAD SPEL (NUEVO)
    // ====================================================================

    /**
     * Devuelve el ID del cliente asociado al pedido.
     * CRUCIAL para seguridad SPEL: (@pedidoService.obtenerClienteIdDelPedido(#id))
     */
    @Transactional(readOnly = true)
    public Long obtenerClienteIdDelPedido(Long pedidoId) {
        return pedidoRepository.findById(pedidoId)
                .map(Pedido::getCliente) // Asume que Pedido tiene un getCliente() que devuelve la entidad Cliente
                .map(Cliente::getIdCliente) // Asume que Cliente tiene getIdCliente()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con ID: " + pedidoId));
    }

    // ====================================================================
    // MÉTODOS DE COHERENCIA (Nombres ajustados al Controller)
    // ====================================================================

    /** Obtiene todos los pedidos. Usado por el controlador (GET /api/pedidos). */
    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerTodosLosPedidos() {
        return obtenerTodosLosPedidosDTO();
    }

    /** Obtiene un pedido por ID. Usado por el controlador (GET /api/pedidos/{id}). */
    @Transactional(readOnly = true)
    public PedidoDTO obtenerPedidoPorId(Long id) {
        return obtenerPedidoPorIdDTO(id);
    }

    /** Obtiene pedidos por cliente ID. Usado por el controlador (GET /api/pedidos/me y GESTOR). */
    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosPorClienteId(Long clienteId) {
        return obtenerPedidosPorClienteIdDTO(clienteId);
    }

    // ====================================================================
    // MÉTODOS EXISTENTES (Manteniendo la lógica original)
    // ====================================================================

    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerTodosLosPedidosDTO() {
        List<Pedido> pedidos = pedidoRepository.findAll();
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PedidoDTO obtenerPedidoPorIdDTO(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con ID: " + id));
        return new PedidoDTO(pedido);
    }

    @Transactional
    public PedidoDTO crearPedido(PedidoDTO pedidoDTO) {
        Pedido pedido = pedidoDTO.toEntity();
        Cliente cliente = clienteRepository.findById(pedidoDTO.getClienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " + pedidoDTO.getClienteId()));
        pedido.setCliente(cliente);

        Tienda tienda = tiendaRepository.findById(pedidoDTO.getTiendaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con ID: " + pedidoDTO.getTiendaId()));
        pedido.setTienda(tienda);

        Pedido nuevoPedido = pedidoRepository.save(pedido);
        historialClienteService.registrarAccion(cliente.getIdCliente(), "Pedido creado con ID: " + nuevoPedido.getIdPedido());
        return new PedidoDTO(nuevoPedido);
    }

    @Transactional
    public PedidoDTO actualizarPedido(Long id, PedidoDTO pedidoDTO) {
        Pedido pedidoExistente = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con ID: " + id));

        LocalDate fechaPedidoAnterior = pedidoExistente.getFechaPedido();
        String estadoAnterior = pedidoExistente.getEstado();
        Double totalAnterior = pedidoExistente.getTotal();
        Cliente clienteAnterior = pedidoExistente.getCliente();
        Tienda tiendaAnterior = pedidoExistente.getTienda();

        pedidoExistente.setFechaPedido(pedidoDTO.getFechaPedido());
        pedidoExistente.setEstado(pedidoDTO.getEstado());
        pedidoExistente.setTotal(pedidoDTO.getTotal());

        Cliente clienteNuevo = clienteRepository.findById(pedidoDTO.getClienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con ID: " + pedidoDTO.getClienteId()));
        pedidoExistente.setCliente(clienteNuevo);

        Tienda tiendaNuevo = tiendaRepository.findById(pedidoDTO.getTiendaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con ID: " + pedidoDTO.getTiendaId()));
        pedidoExistente.setTienda(tiendaNuevo);

        Pedido pedidoActualizado = pedidoRepository.save(pedidoExistente);

        if (!pedidoActualizado.getFechaPedido().equals(fechaPedidoAnterior)) {
            historialClienteService.registrarAccion(clienteNuevo.getIdCliente(), "Fecha del pedido " + id + " actualizada a: " + pedidoActualizado.getFechaPedido());
        }
        if (!pedidoActualizado.getEstado().equals(estadoAnterior)) {
            historialClienteService.registrarAccion(clienteNuevo.getIdCliente(), "Estado del pedido " + id + " actualizado a: " + pedidoActualizado.getEstado());
        }
        if (!pedidoActualizado.getTotal().equals(totalAnterior)) {
            historialClienteService.registrarAccion(clienteNuevo.getIdCliente(), "Total del pedido " + id + " actualizado a: " + pedidoActualizado.getTotal());
        }
        if (!clienteNuevo.equals(clienteAnterior)) {
            historialClienteService.registrarAccion(clienteNuevo.getIdCliente(), "Cliente del pedido " + id + " actualizado a ID: " + clienteNuevo.getIdCliente());
        }
        if (!tiendaNuevo.equals(tiendaAnterior)) {
            historialClienteService.registrarAccion(clienteNuevo.getIdCliente(), "Tienda del pedido " + id + " actualizada a ID: " + tiendaNuevo.getIdTienda());
        }

        return new PedidoDTO(pedidoActualizado);
    }

    @Transactional
    public void eliminarPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con ID: " + id));
        Cliente clienteAsociado = pedido.getCliente();
        pedidoRepository.deleteById(id);
        if (clienteAsociado != null) {
            historialClienteService.registrarAccion(clienteAsociado.getIdCliente(), "Pedido con ID: " + id + " eliminado");
        }
    }

    // Métodos personalizados originales
    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosPorFechaPedidoDTO(LocalDate fechaPedido) {
        List<Pedido> pedidos = pedidoRepository.findByFechaPedido(fechaPedido);
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosPorEstadoDTO(String estado) {
        List<Pedido> pedidos = pedidoRepository.findByEstado(estado);
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosPorClienteIdDTO(Long clienteId) {
        List<Pedido> pedidos = pedidoRepository.findByClienteId(clienteId);
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosEntreFechasDTO(LocalDate fechaInicio, LocalDate fechaFin) {
        List<Pedido> pedidos = pedidoRepository.findByFechaPedidoBetween(fechaInicio, fechaFin);
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosConTotalMayorQueDTO(Double total) {
        List<Pedido> pedidos = pedidoRepository.findByTotalGreaterThan(total);
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosPorTiendaIdDTO(Long tiendaId) {
        List<Pedido> pedidos = pedidoRepository.findByTiendaId(tiendaId);
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO> obtenerPedidosPorImpresionIdDTO(Long impresionId) {
        List<Pedido> pedidos = pedidoRepository.findByImpresionesIdImpresion(impresionId);
        return pedidos.stream()
                .map(PedidoDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<Pedido> findAllPedidos() {
        return pedidoRepository.findAll();
    }
}