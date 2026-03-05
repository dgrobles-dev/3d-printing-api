package com.impresion3dastur.impresion3dastur_spring.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRespuestaDTO {
    private String tokenAcceso;
    private String tipoToken = "Bearer";
    private String rol;
    private Long id; // ID del Usuario/Cliente
}