package com.impresion3dastur.impresion3dastur_spring.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "historial_clientes")
public class HistorialCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private String accion;

    @ManyToOne // Establecemos una relación muchos-a-uno con Cliente
    @JoinColumn(name = "cliente_id", nullable = false) // Especificamos la columna de clave foránea
    private Cliente cliente;

    public HistorialCliente(Cliente cliente, String accion) { // Asegúrate de tener este constructor
        this.cliente = cliente;
        this.accion = accion;
    }
}