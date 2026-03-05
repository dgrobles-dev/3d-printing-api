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
@Table(name = "localidades") // Especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad.
public class Localidad {

    @Id // Marca este campo (idLocalidad) como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Especifica cómo se generará el valor de la clave primaria (autoincremental).
    private Long idLocalidad; // Campo para almacenar el ID único de cada localidad.

    @Column(nullable = false) // Mapea este campo (nombre) a una columna en la tabla que no puede ser nula.
    private String nombre; // Campo para almacenar el nombre de la localidad (ej: Oviedo, Gijón).

    @Column(nullable = false, unique = true, length = 100) // Mapea este campo (codigoPostal) a una columna que no puede ser nula y debe tener valores únicos.
    private String codigoPostal; // Campo para almacenar el código postal de la localidad (debe ser único).

    private String region; // Campo para almacenar la región a la que pertenece la localidad (ej: Asturias). Puede ser nulo.

    private String pais; // Campo para almacenar el país al que pertenece la localidad (ej: España). Puede ser nulo.

    @OneToMany(mappedBy = "localidad")
    private List<Tienda> tiendas = new ArrayList<>();
    // @OneToMany: Define una relación de uno a muchos con la entidad Tienda (una localidad puede tener varias tiendas).
    // mappedBy = "localidad": Indica que la relación está mapeada por el atributo "localidad" en la clase Tienda (donde se encuentra la anotación @ManyToOne que define el lado "muchos" de la relación).
    // Nota: No se incluyen 'cascade' ni 'orphanRemoval' por ahora para esta relación.
}