package com.impresion3dastur.impresion3dastur_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.impresion3dastur.impresion3dastur_spring.model.Localidad;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LocalidadDTO {
    private Long idLocalidad;
    private String nombre;
    private String codigoPostal;
    private String region;
    private String pais;

    public LocalidadDTO(Localidad localidad) {
        this.idLocalidad = localidad.getIdLocalidad();
        this.nombre = localidad.getNombre();
        this.codigoPostal = localidad.getCodigoPostal();
        this.region = localidad.getRegion();
        this.pais = localidad.getPais();
    }

    public Localidad toEntity() {
        Localidad localidad = new Localidad();
        localidad.setIdLocalidad(this.idLocalidad);
        localidad.setNombre(this.nombre);
        localidad.setCodigoPostal(this.codigoPostal);
        localidad.setRegion(this.region);
        localidad.setPais(this.pais);
        return localidad;
    }
}