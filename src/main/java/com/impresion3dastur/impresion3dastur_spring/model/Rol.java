package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Data
@NoArgsConstructor
@Entity
@Table(name = "roles")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRol;

    // Utilizamos EnumType.STRING para guardar el nombre del rol como texto
    @Enumerated(EnumType.STRING)
    @Column(length = 20, unique = true)
    private NombreRol nombre;

    public Rol(NombreRol nombre) {
        this.nombre = nombre;
    }
}