package com.impresion3dastur.impresion3dastur_spring.security;

import com.impresion3dastur.impresion3dastur_spring.model.Usuario;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

// Usamos Lombok para los getters y setters automáticos
@Getter
@Setter
// Implementa la nueva interfaz
public class CustomUserDetailsImpl implements CustomUserDetails {

    // Usamos Long para el ID de Usuario/Cliente
    private Long id;
    private String email;
    private String password;
    private String nombreCompleto;
    private Collection<? extends GrantedAuthority> authorities;

    public CustomUserDetailsImpl(Long id, String email, String password, String nombreCompleto, Collection<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.authorities = authorities;
    }

    // Método estático para construir la implementación desde la entidad Usuario
    public static CustomUserDetailsImpl build(Usuario usuario) {
        // Mapea los Roles a GrantedAuthority
        List<GrantedAuthority> authorities = usuario.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getNombre().name()))
                .collect(Collectors.toList());

        // CRUCIAL: Necesitamos asegurarnos de que el cliente exista para obtener el nombre completo
        String nombre = "Usuario";
        if (usuario.getCliente() != null) {
            nombre = usuario.getCliente().getNombre() + " " + usuario.getCliente().getApellido();
        }

        return new CustomUserDetailsImpl(
                // Usa el campo ID correcto de tu entidad Usuario: idUsuario
                usuario.getIdUsuario(),
                usuario.getEmail(),
                usuario.getPassword(),
                nombre,
                authorities);
    }

    // --- Implementación de CustomUserDetails ---
    @Override
    public Long getId() {
        return id;
    }

    @Override
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    // --- Implementación de UserDetails (requerida por Spring) ---
    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    // Dejar todos los booleans en true por defecto para no restringir la cuenta
    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }
}