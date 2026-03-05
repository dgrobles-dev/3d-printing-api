package com.impresion3dastur.impresion3dastur_spring.dto.auth;

import lombok.Data;

@Data
public class RegistroDTO {
    private String nombre;
    private String apellido;
    private String email;
    private String password;
    private String telefono;
    private String direccion;
    private String nif;
}