package com.impresion3dastur.impresion3dastur_spring.security;

import org.springframework.security.core.userdetails.UserDetails;

// Interfaz para extender UserDetails y añadir campos customizados
public interface CustomUserDetails extends UserDetails {

    Long getId();

    String getNombreCompleto();
}