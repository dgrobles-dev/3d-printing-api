package com.impresion3dastur.impresion3dastur_spring.repository;


import com.impresion3dastur.impresion3dastur_spring.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    // 1. Buscar pedido por fecha de pedido (consulta derivada)
    List<Pedido> findByFechaPedido(LocalDate fechaPedido);

    // 2. Buscar pedidos por estado (consulta derivada)
    List<Pedido> findByEstado(String estado);

    // 3. Buscar pedidos de un cliente específico (consulta @Query con JPQL)
    @Query("SELECT p FROM Pedido p WHERE p.cliente.idCliente = :clienteId")
    List<Pedido> findByClienteId(@Param("clienteId") Long clienteId);

    // 4. Buscar pedidos realizados entre dos fechas (consulta @Query con JPQL)
    @Query("SELECT p FROM Pedido p WHERE p.fechaPedido BETWEEN :fechaInicio AND :fechaFin")
    List<Pedido> findByFechaPedidoBetween(@Param("fechaInicio") LocalDate fechaInicio, @Param("fechaFin") LocalDate fechaFin);

    // 5. Buscar pedidos con un total mayor que un valor dado (consulta @Query con JPQL)
    @Query("SELECT p FROM Pedido p WHERE p.total > :total")
    List<Pedido> findByTotalGreaterThan(@Param("total") Double total);

    // 6. Buscar pedidos asociados a una tienda específica (consulta @Query con JPQL)
    @Query("SELECT p FROM Pedido p WHERE p.tienda.idTienda = :tiendaId")
    List<Pedido> findByTiendaId(@Param("tiendaId") Long tiendaId);

    // 7. Buscar pedidos que contengan una impresión 3D específica
    @Query("SELECT p FROM Pedido p JOIN p.impresiones i WHERE i.idImpresion = :impresionId")
    List<Pedido> findByImpresionesIdImpresion(@Param("impresionId") Long impresionId);
}