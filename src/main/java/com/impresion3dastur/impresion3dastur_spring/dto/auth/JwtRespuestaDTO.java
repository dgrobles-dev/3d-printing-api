package com.impresion3dastur.impresion3dastur_spring.dto.auth;

import lombok.Data;

@Data
public class JwtRespuestaDTO {
    private String tokenAcceso;
    private String tipoToken = "Bearer";
    private String rol;
    private Long id; // ID del Cliente o Gestor

    public JwtRespuestaDTO(String tokenAcceso, String rol, Long id) {
        this.tokenAcceso = tokenAcceso;
        this.rol = rol;
        this.id = id;
    }
}