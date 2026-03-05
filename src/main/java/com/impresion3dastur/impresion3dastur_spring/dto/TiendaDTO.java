package com.impresion3dastur.impresion3dastur_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.impresion3dastur.impresion3dastur_spring.model.Tienda;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TiendaDTO {
    private Long idTienda;
    private String nombre;
    private String direccion;
    private String telefono;
    private String email;
    private Long localidadId; // Usamos el ID de la localidad

    public TiendaDTO(Tienda tienda) {
        this.idTienda = tienda.getIdTienda();
        this.nombre = tienda.getNombre();
        this.direccion = tienda.getDireccion();
        this.telefono = tienda.getTelefono();
        this.email = tienda.getEmail();
        this.localidadId = tienda.getLocalidad().getIdLocalidad(); // Obtenemos el ID de la Localidad
    }

    public Tienda toEntity() {
        Tienda tienda = new Tienda();
        tienda.setIdTienda(this.idTienda);
        tienda.setNombre(this.nombre);
        tienda.setDireccion(this.direccion);
        tienda.setTelefono(this.telefono);
        tienda.setEmail(this.email);
        return tienda;
    }
}
