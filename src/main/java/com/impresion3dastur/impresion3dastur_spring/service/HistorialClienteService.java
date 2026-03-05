package com.impresion3dastur.impresion3dastur_spring.service;

import com.impresion3dastur.impresion3dastur_spring.model.Cliente;
import com.impresion3dastur.impresion3dastur_spring.model.HistorialCliente;
import com.impresion3dastur.impresion3dastur_spring.repository.HistorialClienteRepository;
import com.impresion3dastur.impresion3dastur_spring.repository.ClienteRepository; // Importamos ClienteRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class HistorialClienteService {

    private final HistorialClienteRepository historialClienteRepository;
    private final ClienteRepository clienteRepository; // Inyectamos ClienteRepository

    @Autowired
    public HistorialClienteService(HistorialClienteRepository historialClienteRepository, ClienteRepository clienteRepository) {
        this.historialClienteRepository = historialClienteRepository;
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public void registrarAccion(Long clienteId, String accion) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con ID: " + clienteId));
        HistorialCliente historial = new HistorialCliente(cliente, accion); // Usamos la entidad Cliente
        historialClienteRepository.save(historial);
    }

    @Transactional(readOnly = true)
    public List<HistorialCliente> obtenerHistorialPorClienteId(Long clienteId) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(clienteId);
        return historialClienteRepository.findByClienteOrderByFechaDesc(cliente); // Buscamos por la entidad Cliente
    }
}