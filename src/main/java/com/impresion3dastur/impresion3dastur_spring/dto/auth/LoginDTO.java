package com.impresion3dastur.impresion3dastur_spring.dto.auth;

import lombok.Data;

@Data
public class LoginDTO {
    private String email;
    private String password;
}