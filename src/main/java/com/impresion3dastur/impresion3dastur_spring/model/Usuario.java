package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "usuarios", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"email"})
})
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // La contraseña debe ser un campo largo, ya que se almacena encriptada
    @Column(nullable = false, length = 120)
    private String password;

    // Relación Muchos a Muchos para Roles: Un usuario puede tener varios roles
    @ManyToMany(fetch = FetchType.EAGER) // Carga los roles inmediatamente con el usuario
    @JoinTable(name = "usuario_roles",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id"))
    private Set<Rol> roles;

    // Relación Uno a Uno opcional: Vincula el usuario de login con la entidad Cliente
    // Un solo Usuario puede estar asociado con un Cliente (y viceversa)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", unique = true)
    private Cliente cliente;

    // Constructor para registro
    public Usuario(String email, String password, Set<Rol> roles) {
        this.email = email;
        this.password = password;
        this.roles = roles;
    }
}