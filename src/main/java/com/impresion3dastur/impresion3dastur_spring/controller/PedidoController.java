package com.impresion3dastur.impresion3dastur_spring.controller;

import com.impresion3dastur.impresion3dastur_spring.dto.PedidoDTO;
import com.impresion3dastur.impresion3dastur_spring.service.PedidoService;
import com.impresion3dastur.impresion3dastur_spring.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final ClienteService clienteService;

    // --- LÓGICA DE SEGURIDAD SPEL ---
    private static final String ONLY_GESTOR = "hasRole('ROLE_GESTOR')";

    // Gestor O el Cliente logueado es el dueño del pedido con ese ID
    private static final String GESTOR_OR_OWNER_PEDIDO =
            "hasRole('ROLE_GESTOR') or (hasRole('ROLE_CLIENTE') and @pedidoService.obtenerClienteIdDelPedido(#id) == @clienteService.obtenerClienteIdDeUsuarioActual())";
    // --- FIN LÓGICA DE SEGURIDAD ---

    @Autowired
    public PedidoController(PedidoService pedidoService, ClienteService clienteService) {
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
    }

    /** Obtener todos los pedidos (SOLO GESTORES) */
    @GetMapping
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerTodosLosPedidos() {
        // CORREGIDO: Llama al método según la interfaz actualizada
        List<PedidoDTO> pedidos = pedidoService.obtenerTodosLosPedidos();
        return ResponseEntity.ok(pedidos);
    }

    /** Obtener pedidos del cliente logueado (SOLO CLIENTES) */
    @GetMapping("/me")
    @PreAuthorize("hasRole('ROLE_CLIENTE')")
    public ResponseEntity<List<PedidoDTO>> obtenerMisPedidos() {
        // CORREGIDO: Llama al método según la interfaz actualizada
        Long clienteId = clienteService.obtenerClienteIdDeUsuarioActual();
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosPorClienteId(clienteId);
        return ResponseEntity.ok(pedidos);
    }

    /** Obtener pedido por ID (Gestor O Cliente dueño) */
    @GetMapping("/{id}")
    @PreAuthorize(GESTOR_OR_OWNER_PEDIDO)
    public ResponseEntity<PedidoDTO> obtenerPedidoPorId(@PathVariable Long id) {
        // CORREGIDO: Llama al método según la interfaz actualizada
        PedidoDTO pedido = pedidoService.obtenerPedidoPorId(id);
        return ResponseEntity.ok(pedido);
    }

    /** Crear un nuevo pedido (Gestor O Cliente) */
    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_GESTOR', 'ROLE_CLIENTE')")
    public ResponseEntity<PedidoDTO> crearPedido(@RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO nuevoPedido = pedidoService.crearPedido(pedidoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPedido);
    }

    /** Actualizar un pedido (SOLO GESTORES) */
    @PutMapping("/{id}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<PedidoDTO> actualizarPedido(@PathVariable Long id, @RequestBody PedidoDTO pedidoDTO) {
        PedidoDTO pedidoActualizado = pedidoService.actualizarPedido(id, pedidoDTO);
        return ResponseEntity.ok(pedidoActualizado);
    }

    /** Eliminar un pedido (SOLO GESTORES) */
    @DeleteMapping("/{id}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }

    // --- Métodos de Búsqueda (SOLO GESTORES) ---

    @GetMapping("/fecha/{fecha}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosPorFechaPedido(@PathVariable LocalDate fecha) {
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosPorFechaPedidoDTO(fecha);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/estado/{estado}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosPorEstado(@PathVariable String estado) {
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosPorEstadoDTO(estado);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/cliente/{clienteId}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosPorClienteId(@PathVariable Long clienteId) {
        // CORREGIDO: Llama al método según la interfaz actualizada
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosPorClienteId(clienteId);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/fechas")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosEntreFechas(
            @RequestParam("inicio") LocalDate fechaInicio,
            @RequestParam("fin") LocalDate fechaFin) {
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosEntreFechasDTO(fechaInicio, fechaFin);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/total-mayor-que/{total}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosConTotalMayorQue(@PathVariable Double total) {
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosConTotalMayorQueDTO(total);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/tienda/{tiendaId}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosPorTiendaId(@PathVariable Long tiendaId) {
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosPorTiendaIdDTO(tiendaId);
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/impresion/{impresionId}")
    @PreAuthorize(ONLY_GESTOR)
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosPorImpresionId(@PathVariable Long impresionId) {
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidosPorImpresionIdDTO(impresionId);
        return ResponseEntity.ok(pedidos);
    }
}