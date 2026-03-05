package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    // 1. Buscar empleado por email (consulta derivada)
    Optional<Empleado> findByEmail(String email);

    // 2. Buscar empleados por nombre (consulta derivada)
    List<Empleado> findByNombre(String nombre);

    // 3. Buscar empleados por nombre y apellido (consulta derivada)
    List<Empleado> findByNombreAndApellido(String nombre, String apellido);

    // 4. Buscar empleados que trabajan en una tienda específica (consulta @Query con JPQL)
    @Query("SELECT e FROM Empleado e WHERE e.tienda.idTienda = :tiendaId")
    List<Empleado> findByTiendaId(@Param("tiendaId") Long tiendaId);

    // 5. Buscar empleados con un cargo específico (consulta @Query con JPQL)
    @Query("SELECT e FROM Empleado e WHERE e.cargo = :cargo")
    List<Empleado> findByCargo(@Param("cargo") String cargo);

    // 6. Buscar empleados ordenados por apellido (consulta @Query con JPQL)
    @Query("SELECT e FROM Empleado e ORDER BY e.apellido ASC")
    List<Empleado> findAllOrderByApellidoAsc();

    //7.  Buscar empleados por nombre o apellido
    @Query("SELECT e FROM Empleado e WHERE e.nombre = :nombre OR e.apellido = :apellido")
    List<Empleado> findByNombreOrApellido(@Param("nombre") String nombre, @Param("apellido") String apellido);
}
