package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Data // Anotación de Lombok que genera automáticamente los métodos toString(), equals(), hashCode(), getters y setters para todos los campos de la clase.
@NoArgsConstructor // Anotación de Lombok que genera un constructor sin argumentos (necesario para Hibernate).
@AllArgsConstructor // Anotación de Lombok que genera un constructor con un argumento para cada campo de la clase.
@Entity // Indica que esta clase es una entidad JPA y se mapeará a una tabla en la base de datos.
@Table(name = "clientes")
public class Cliente {

    @Id//clave primaria autoincremental
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellido", nullable = false)
    private String apellido;

    @Column(name = "email", nullable = false, unique = true, length = 100) // Añadimos length = 100
    private String email;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "direccion")
    private String direccion;

    // La relación se define en la entidad Pedido con @ManyToOne
    // mappedBy = "cliente" indica que el campo 'cliente' en la clase Pedido es el dueño de la relación
    // cascade = CascadeType.ALL propaga todas las operaciones (persist, remove, merge, etc.)
    // orphanRemoval = true elimina los pedidos huérfanos (sin cliente asociado)
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pedido> pedidos;

    // Nuevo: Relación OneToMany con HistorialCliente
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistorialCliente> historialClientes;


    // Constructor con los campos obligatorios
    public Cliente(String nombre, String apellido, String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

   

}




