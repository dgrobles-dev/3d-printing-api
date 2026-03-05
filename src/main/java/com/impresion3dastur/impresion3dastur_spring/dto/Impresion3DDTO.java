package com.impresion3dastur.impresion3dastur_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.impresion3dastur.impresion3dastur_spring.model.Impresion3D;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Impresion3DDTO {
    private Long idImpresion;
    private String impresion;
    private String descripcion;
    private String material;
    private String color;
    private String dimensiones;
    private Double precio;
    private Long pedidoId; // Añadido para manejar la relación con Pedido

    public Impresion3DDTO(Impresion3D impresion3D) {
        this.idImpresion = impresion3D.getIdImpresion();
        this.impresion = impresion3D.getImpresion();
        this.descripcion = impresion3D.getDescripcion();
        this.material = impresion3D.getMaterial();
        this.color = impresion3D.getColor();
        this.dimensiones = impresion3D.getDimensiones();
        this.precio = impresion3D.getPrecio();
        if (impresion3D.getPedido() != null) {
            this.pedidoId = impresion3D.getPedido().getIdPedido();
        }
    }

    public Impresion3D toEntity() {
        Impresion3D impresion3D = new Impresion3D();
        impresion3D.setIdImpresion(this.idImpresion);
        impresion3D.setImpresion(this.impresion);
        impresion3D.setDescripcion(this.descripcion);
        impresion3D.setMaterial(this.material);
        impresion3D.setColor(this.color);
        impresion3D.setDimensiones(this.dimensiones);
        impresion3D.setPrecio(this.precio);
        // No se establece el Pedido aquí, se hace en el servicio
        return impresion3D;
    }
}
