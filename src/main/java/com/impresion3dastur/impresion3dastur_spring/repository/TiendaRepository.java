package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.Tienda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TiendaRepository extends JpaRepository<Tienda, Long> {
    // 1. Buscar tienda por nombre (consulta derivada)
    Optional<Tienda> findByNombre(String nombre);

    // 2. Buscar tienda por email (consulta derivada)
    Optional<Tienda> findByEmail(String email);

    // 3. Buscar tiendas en una localidad específica (consulta @Query con JPQL)
    @Query("SELECT t FROM Tienda t WHERE t.localidad.idLocalidad = :localidadId")
    List<Tienda> findByLocalidadId(@Param("localidadId") Long localidadId);

    // 4. Buscar tiendas con dirección que contiene una cadena (consulta @Query con JPQL)
    @Query("SELECT t FROM Tienda t WHERE t.direccion LIKE %:direccion%")
    List<Tienda> findByDireccionContaining(@Param("direccion") String direccion);

    // 5. Buscar tiendas ordenadas por nombre (consulta @Query con JPQL)
    @Query("SELECT t FROM Tienda t ORDER BY t.nombre ASC")
    List<Tienda> findAllOrderByNombreAsc();

    // 6. Buscar tiendas que tienen un número de teléfono específico (consulta @Query con JPQL)
    @Query("SELECT t FROM Tienda t WHERE t.telefono = :telefono")
    Optional<Tienda> findByTelefono(@Param("telefono") String telefono);

    // 7. Buscar tiendas que tienen empleados
    @Query("SELECT DISTINCT t FROM Tienda t JOIN t.empleados e")
    List<Tienda> findTiendasConEmpleados();
}
