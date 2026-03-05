package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data // Anotación de Lombok que genera automáticamente los métodos toString(), equals(), hashCode(), getters y setters para todos los campos de la clase.
@NoArgsConstructor // Anotación de Lombok que genera un constructor sin argumentos (necesario para Hibernate).
@AllArgsConstructor // Anotación de Lombok que genera un constructor con un argumento para cada campo de la clase.
@Entity // Indica que esta clase es una entidad JPA y se mapeará a una tabla en la base de datos.
@Table(name = "empleados") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad.
public class Empleado {

    @Id // Marca este campo (idEmpleado) como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Especifica cómo se generará el valor de la clave primaria (autoincremental).
    private Long idEmpleado; // Campo para almacenar el ID único de cada empleado.

    @Column(nullable = false) // Mapea este campo (nombre) a una columna en la tabla que no puede ser nula.
    private String nombre; // Campo para almacenar el nombre del empleado.

    @Column(nullable = false) // Mapea este campo (apellido) a una columna en la tabla que no puede ser nula.
    private String apellido; // Campo para almacenar el apellido del empleado.

    private String cargo; // Campo para almacenar el cargo del empleado. Puede ser nulo.

    @Column(nullable = false, unique = true, length = 100)
    private String telefono; // Campo para almacenar el número de teléfono del empleado. Puede ser nulo.

    @Column(name = "email", nullable = false, unique = true, length = 100) // Añadida la restricción 'unique' para el email, ya que será la clave de login/usuario.
    private String email; // Campo para almacenar el correo electrónico del empleado (debe ser único).

    @ManyToOne(fetch = FetchType.LAZY) // Define una relación de muchos a uno con la entidad Tienda.
    @JoinColumn(name = "tienda_id", nullable = false) // Columna de clave foránea.
    private Tienda tienda; // Referencia a la entidad Tienda.

    // =======================================================
    // NUEVA RELACIÓN PARA SEGURIDAD (VINCULACIÓN AL GESTOR/USUARIO)
    // =======================================================

    // Relación OneToOne opcional: Un Empleado puede (y debe) estar vinculado a un Usuario
    // La clave foránea se coloca en la tabla 'empleados' y apunta al 'idUsuario'
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", unique = true)
    private Usuario usuario; // Campo que referencia al objeto Usuario de login.
}