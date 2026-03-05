package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity // Indica que esta clase es una entidad JPA y se mapeará a una tabla en la base de datos
@Table(name = "pedidos") // Especifica el nombre de la tabla en la base de datos (opcional, por defecto sería "pedido")
@Data // Anotación de Lombok que genera automáticamente los métodos toString(), equals(), hashCode(), getters y setters para todos los campos
@NoArgsConstructor // Anotación de Lombok que genera un constructor sin argumentos (necesario para Hibernate)
public class Pedido {

    @Id // Marca este campo (idPedido) como la clave primaria de la entidad
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Especifica cómo se generará el valor de la clave primaria. IDENTITY indica que la base de datos gestionará la generación (autoincremental)
    private Long idPedido;

    @Column(name = "fecha_pedido", nullable = false) // Mapea el campo fechaPedido a una columna llamada "fecha_pedido" en la tabla. nullable = false indica que esta columna no puede ser nula
    private LocalDate fechaPedido; // Tipo de dato para la fecha del pedido

    @Column(name = "estado", nullable = false) // Mapea el campo estado a una columna llamada "estado". nullable = false indica que no puede ser nula
    private String estado; // Tipo de dato String para el estado del pedido (ej: "Pendiente", "En Proceso", "Enviado")

    @Column(name = "total", nullable = false, precision = 10, scale = 2) // Mapea el campo total a una columna llamada "total". nullable = false indica que no puede ser nulo. precision y scale son sugerencias para números decimales (ej: dinero)
    private Double total; // Tipo de dato Double para el total del pedido


    // Relaciones

    @ManyToOne(fetch = FetchType.LAZY) // Define una relación de muchos a uno con la entidad Cliente (muchos pedidos pueden pertenecer a un cliente). FetchType.LAZY significa que el Cliente se cargará solo cuando se acceda a él
    @JoinColumn(name = "cliente_id", nullable = false) // Especifica la columna de clave foránea en la tabla "pedidos" que referencia la clave primaria de la tabla "clientes". nullable = false indica que cada pedido debe tener un cliente asociado
    private Cliente cliente; // Campo para representar la relación con la entidad Cliente

    //cambiado a EAGER por problemas con el date
    @ManyToOne(fetch = FetchType.EAGER) // Define una relación de muchos a uno con la entidad Tienda (muchos pedidos pueden pertenecer a una tienda). FetchType.LAZY significa que la Tienda se cargará solo cuando se acceda a ella
    @JoinColumn(name = "tienda_id", nullable = false) // Especifica la columna de clave foránea en la tabla "pedidos" que referencia la clave primaria de la tabla "tiendas". nullable = false indica que cada pedido debe estar asociado a una tienda
    private Tienda tienda; // Campo para representar la relación con la entidad Tienda

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Impresion3D> impresiones = new ArrayList<>();
    // @OneToMany: Define una relación de uno a muchos con la entidad Impresion3D (un pedido puede tener varias impresiones).
    // mappedBy = "pedido": Indica que la relación está mapeada por el atributo "pedido" en la clase Impresion3D (donde se encuentra la anotación @ManyToOne que define el lado "muchos" de la relación).
    // cascade = CascadeType.ALL: Define que todas las operaciones (persistir, merge, remove, refresh, detach) realizadas en la entidad Pedido se propagarán a las entidades Impresion3D asociadas. Por ejemplo, si eliminas un Pedido, también se eliminarán sus Impresion3D.
    // orphanRemoval = true: Si una entidad Impresion3D se elimina de la lista "impresiones" de un Pedido, también se eliminará de la base de datos (si no está referenciada por otra entidad).
}