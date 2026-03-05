package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data // Anotación de Lombok que genera automáticamente los métodos toString(), equals(), hashCode(), getters y setters para todos los campos de la clase. Esto reduce la cantidad de código boilerplate que tendrías que escribir manualmente.
@NoArgsConstructor // Anotación de Lombok que genera un constructor sin argumentos (es decir, un constructor que no recibe ningún parámetro). Hibernate requiere que las entidades tengan un constructor sin argumentos.
@AllArgsConstructor // Anotación de Lombok que genera un constructor con un argumento para cada campo de la clase. Esto facilita la creación de instancias de la clase con todos sus atributos inicializados.
@Entity // Indica que esta clase es una entidad JPA. Esto significa que cada instancia de esta clase se mapeará a una fila en una tabla de la base de datos.
@Table(name = "impresiones_3d") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad. Si no se especifica, Hibernate utilizará el nombre de la clase por defecto (en este caso, "Impresion3D").
public class Impresion3D {

    @Id // Marca este campo (idImpresion) como la clave primaria de la entidad. La clave primaria es un identificador único para cada fila en la tabla.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Especifica cómo se generará el valor de la clave primaria.
    // GenerationType.IDENTITY indica que la base de datos gestionará la generación del ID (normalmente mediante una columna autoincremental).
    private Long idImpresion; // Campo para almacenar el ID único de cada impresión 3D. El tipo Long es común para claves primarias.

    @Column(nullable = false) // Mapea este campo (impresion) a una columna en la tabla.
    // nullable = false indica que esta columna no puede contener valores nulos en la base de datos; es un campo obligatorio.
    private String impresion; // Campo para almacenar el nombre o título de la impresión 3D.

    private String descripcion; // Campo para almacenar una descripción opcional de la impresión 3D. Al no tener anotación @Column, se mapeará a una columna llamada "descripcion" y podrá ser nulo por defecto.

    private String material; // Campo para almacenar el material de la impresión 3D. Se mapeará a una columna llamada "material" y podrá ser nulo por defecto.

    private String color; // Campo para almacenar el color de la impresión 3D. Se mapeará a una columna llamada "color" y podrá ser nulo por defecto.

    private String dimensiones; // Campo para almacenar las dimensiones de la impresión 3D. Se mapeará a una columna llamada "dimensiones" y podrá ser nulo por defecto.

    @Column(nullable = false) // Mapea este campo (precio) a una columna en la tabla.
    // nullable = false indica que esta columna no puede contener valores nulos en la base de datos; el precio es un campo obligatorio.
    private Double precio; // Campo para almacenar el precio de la impresión 3D. El tipo Double se usa para números de punto flotante.

    @ManyToOne(fetch = FetchType.LAZY) // Define una relación de muchos a uno con la entidad Pedido.
    // Esto significa que muchas instancias de Impresion3D pueden estar asociadas a una única instancia de Pedido.
    // fetch = FetchType.LAZY indica que la entidad Pedido asociada se cargará de la base de datos solo cuando se acceda explícitamente a ella (para mejorar el rendimiento).
    @JoinColumn(name = "pedido_id", nullable = false) // Especifica la columna de clave foránea en la tabla "impresiones_3d" que se utiliza para referenciar la clave primaria de la tabla "pedidos".
    // name = "pedido_id" indica el nombre de la columna en la tabla "impresiones_3d" que contendrá el ID del Pedido asociado.
    // nullable = false indica que cada Impresion3D debe estar asociada a un Pedido; la columna "pedido_id" no puede ser nula.
    private Pedido pedido; // Campo para representar la relación con la entidad Pedido. Contiene una referencia al objeto Pedido al que pertenece esta impresión 3D.
}
