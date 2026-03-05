package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.Cliente;
import com.impresion3dastur.impresion3dastur_spring.model.HistorialCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HistorialClienteRepository extends JpaRepository<HistorialCliente, Long> {

    List<HistorialCliente> findByClienteOrderByFechaDesc(Cliente cliente); // Modificamos el método para buscar por la entidad Cliente
}
