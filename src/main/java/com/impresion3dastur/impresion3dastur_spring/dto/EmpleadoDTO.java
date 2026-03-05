package com.impresion3dastur.impresion3dastur_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.impresion3dastur.impresion3dastur_spring.model.Empleado;
import com.impresion3dastur.impresion3dastur_spring.model.Tienda; // Importa la clase Tienda para manejar la relación

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpleadoDTO {
    private Long idEmpleado;
    private String nombre;
    private String apellido;
    private String cargo;
    private String telefono;
    private String email;
    private Long tiendaId; // Usamos el ID de la tienda en lugar del objeto Tienda completo

    public EmpleadoDTO(Empleado empleado) {
        this.idEmpleado = empleado.getIdEmpleado();
        this.nombre = empleado.getNombre();
        this.apellido = empleado.getApellido();
        this.cargo = empleado.getCargo();
        this.telefono = empleado.getTelefono();
        this.email = empleado.getEmail();
        if (empleado.getTienda() != null) {
            this.tiendaId = empleado.getTienda().getIdTienda();
        }
    }

    public Empleado toEntity() {
        Empleado empleado = new Empleado();
        empleado.setIdEmpleado(this.idEmpleado);
        empleado.setNombre(this.nombre);
        empleado.setApellido(this.apellido);
        empleado.setCargo(this.cargo);
        empleado.setTelefono(this.telefono);
        empleado.setEmail(this.email);
        // En este caso, no establecemos la tienda aquí.  Lo haremos en el servicio.
        return empleado;
    }
}
