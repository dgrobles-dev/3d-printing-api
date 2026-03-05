package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Métodos clave para Spring Security: buscar por email y verificar existencia
    Optional<Usuario> findByEmail(String email);
    Boolean existsByEmail(String email);
}