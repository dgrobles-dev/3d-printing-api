package com.impresion3dastur.impresion3dastur_spring.dto;

import com.impresion3dastur.impresion3dastur_spring.model.Pedido;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.impresion3dastur.impresion3dastur_spring.model.Cliente; // Importa la clase Cliente

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDTO {
    private Long idCliente;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String direccion;
    private List<Long> pedidosIds; //  aqui esta la lista de IDs de los pedidos asociados al cliente concreto

    // Constructor que recibe un objeto Cliente, IoC +
    public ClienteDTO(Cliente cliente) {
        this.idCliente = cliente.getIdCliente();
        this.nombre = cliente.getNombre();
        this.apellido = cliente.getApellido();
        this.email = cliente.getEmail();
        this.telefono = cliente.getTelefono();
        this.direccion = cliente.getDireccion();
        this.pedidosIds = cliente.getPedidos() != null ? cliente.getPedidos().stream()
                .map(Pedido::getIdPedido)
                .collect(Collectors.toList()) : null;
    }

    public Cliente toEntity() {
        Cliente cliente = new Cliente();
        cliente.setNombre(this.nombre);
        cliente.setApellido(this.apellido);
        cliente.setEmail(this.email);
        cliente.setTelefono(this.telefono);
        cliente.setDireccion(this.direccion);
        return cliente;
    }
}

