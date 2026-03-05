package com.impresion3dastur.impresion3dastur_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.impresion3dastur.impresion3dastur_spring.model.Pedido;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
    private Long idPedido;
    private Long clienteId;  // Usamos el ID del cliente
    private Long tiendaId;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaPedido;
    private String estado;
    private Double total;

    public PedidoDTO(Pedido pedido) {
        this.idPedido = pedido.getIdPedido();
        this.clienteId = pedido.getCliente().getIdCliente(); // Obtenemos el ID
        this.tiendaId = pedido.getTienda().getIdTienda();
        this.fechaPedido = pedido.getFechaPedido();
        this.estado = pedido.getEstado();
        this.total = pedido.getTotal();
    }

    public Pedido toEntity() {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(this.idPedido);
        // Necesitamos un servicio o repositorio de Cliente para obtener la entidad completa
        // No podemos simplemente crear un nuevo Cliente con solo el ID.  Esto se hace en el Servicio.
        // Lo mismo para Tienda
        pedido.setFechaPedido(this.fechaPedido);
        pedido.setEstado(this.estado);
        pedido.setTotal(this.total);
        return pedido;
    }
}
