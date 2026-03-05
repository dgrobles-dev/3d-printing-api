package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Data // Anotación de Lombok que genera automáticamente los métodos toString(), equals(), hashCode(), getters y setters para todos los campos de la clase.
@NoArgsConstructor // Anotación de Lombok que genera un constructor sin argumentos (necesario para Hibernate).
@AllArgsConstructor // Anotación de Lombok que genera un constructor con un argumento para cada campo de la clase.
@Entity // Indica que esta clase es una entidad JPA y se mapeará a una tabla en la base de datos.
@Table(name = "tiendas") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad.
public class Tienda {

    @Id // Marca este campo (idTienda) como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Especifica cómo se generará el valor de la clave primaria (autoincremental).
    private Long idTienda; // Campo para almacenar el ID único de cada tienda.

    @Column(nullable = false) // Mapea este campo (nombre) a una columna en la tabla que no puede ser nula.
    private String nombre; // Campo para almacenar el nombre de la tienda.

    private String direccion; // Campo para almacenar la dirección de la tienda. Puede ser nulo.

    private String telefono; // Campo para almacenar el número de teléfono de la tienda. Puede ser nulo.

    @Column(name = "email", nullable = false, length = 100) // Mapea este campo (email) a una columna que no puede ser nula y debe tener valores únicos.
    private String email; // Campo para almacenar el correo electrónico de la tienda (debe ser único).

    @OneToMany(mappedBy = "tienda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pedido> pedidos = new ArrayList<>();
    // @OneToMany: Define una relación de uno a muchos con la entidad Pedido (una tienda puede tener varios pedidos).
    // mappedBy = "tienda": Indica que la relación está mapeada por el atributo "tienda" en la clase Pedido (donde se encuentra la anotación @ManyToOne que define el lado "muchos" de la relación).
    // cascade = CascadeType.ALL: Define que todas las operaciones realizadas en la entidad Tienda se propagarán a las entidades Pedido asociadas.
    // orphanRemoval = true: Si un Pedido se elimina de la lista "pedidos" de una Tienda, también se eliminará de la base de datos (si no está referenciado por otra entidad).

    @OneToMany(mappedBy = "tienda")
    private List<Empleado> empleados = new ArrayList<>();
    // @OneToMany: Define una relación de uno a muchos con la entidad Empleado (una tienda puede tener varios empleados).
    // mappedBy = "tienda": Indica que la relación está mapeada por el atributo "tienda" en la clase Empleado (donde se encuentra la anotación @ManyToOne que define el lado "muchos" de la relación).
    // Nota: No se incluyen 'cascade' ni 'orphanRemoval' por ahora para esta relación.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "localidad_id", nullable = false)
    private Localidad localidad;
    // @ManyToOne: Define una relación de muchos a uno con la entidad Localidad (muchas tiendas pueden pertenecer a una localidad). FetchType.LAZY significa que la Localidad se cargará solo cuando se acceda a ella.
    // @JoinColumn: Especifica la columna de clave foránea en la tabla "tiendas" que referencia la clave primaria de la tabla "localidades". nullable = false indica que cada tienda debe estar asociada a una localidad.
}