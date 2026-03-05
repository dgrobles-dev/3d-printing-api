package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.Impresion3D;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Impresion3DRepository extends JpaRepository<Impresion3D, Long> {

    // 1. Buscar impresión por nombre de impresión (consulta derivada)
    Optional<Impresion3D> findByImpresion(String impresion);

    // 2. Buscar impresiones por material (consulta derivada)
    List<Impresion3D> findByMaterial(String material);

    // 3. Buscar impresiones por color (consulta derivada)
    List<Impresion3D> findByColor(String color);

    // 4. Buscar impresiones con un precio menor o igual a un valor dado (consulta @Query con JPQL)
    @Query("SELECT i FROM Impresion3D i WHERE i.precio <= :precioMaximo")
    List<Impresion3D> findByPrecioLessThanEqual(@Param("precioMaximo") Double precioMaximo);

    // 5. Buscar impresiones ordenadas por precio descendente (consulta @Query con JPQL)
    @Query("SELECT i FROM Impresion3D i ORDER BY i.precio DESC")
    List<Impresion3D> findAllOrderByPrecioDesc();

    // 6. Buscar impresiones que pertenecen a un pedido específico (consulta @Query con JPQL)
    @Query("SELECT i FROM Impresion3D i WHERE i.pedido.idPedido = :pedidoId")
    List<Impresion3D> findByPedidoId(@Param("pedidoId") Long pedidoId);

    // 7. Buscar impresiones que contengan una cadena en la descripción
    @Query("SELECT i FROM Impresion3D i WHERE i.descripcion LIKE %:cadena%")
    List<Impresion3D> findByDescripcionContaining(@Param("cadena") String cadena);
}
