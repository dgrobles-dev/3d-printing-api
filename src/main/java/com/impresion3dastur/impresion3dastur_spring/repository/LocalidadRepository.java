package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.Localidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LocalidadRepository extends JpaRepository<Localidad, Long> {
    // 1. Buscar localidad por nombre (consulta derivada)
    Optional<Localidad> findByNombre(String nombre);

    // 2. Buscar localidad por código postal (consulta derivada)
    Optional<Localidad> findByCodigoPostal(String codigoPostal);



    // 3. Buscar localidades que contengan una cadena en el nombre (consulta @Query con JPQL)
    @Query("SELECT l FROM Localidad l WHERE l.nombre LIKE %:nombre%")
    List<Localidad> findByNombreContaining(@Param("nombre") String nombre);

    // 4. Buscar localidades ordenadas por nombre (consulta @Query con JPQL)
    @Query("SELECT l FROM Localidad l ORDER BY l.nombre ASC")
    List<Localidad> findAllOrderByNombreAsc();

    // 5. Buscar localidades con una región específica (consulta @Query con JPQL)
    @Query("SELECT l FROM Localidad l WHERE l.region = :region")
    List<Localidad> findByRegion(@Param("region") String region);

    // 6. Buscar localidades en un país específico (consulta @Query con JPQL)
    @Query("SELECT l FROM Localidad l WHERE l.pais = :pais")
    List<Localidad> findByPais(@Param("pais") String pais);

    // 7. Buscar localidades que tienen tiendas asociadas
    @Query("SELECT DISTINCT l FROM Localidad l JOIN l.tiendas t")
    List<Localidad> findLocalidadesConTiendas();
}
