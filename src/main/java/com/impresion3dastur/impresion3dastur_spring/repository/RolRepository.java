package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.NombreRol;
import com.impresion3dastur.impresion3dastur_spring.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {

    // CORRECCIÓN: Busca por el ENUM NombreRol
    Optional<Rol> findByNombre(NombreRol nombre);

}