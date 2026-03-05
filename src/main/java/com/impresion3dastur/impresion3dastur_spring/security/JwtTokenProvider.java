package com.impresion3dastur.impresion3dastur_spring.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    // Inyecta la clave secreta y el tiempo de expiración desde application.properties
    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private long jwtExpirationInMs;

    /**
     * Obtiene la clave de firma a partir del secreto (que debe ser Base64 codificado).
     */
    private Key key() {
        // Usa Decoders.BASE64 para asegurar que la cadena del properties se convierte a bytes
        // con el tamaño adecuado para HS512.
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    /**
     * Genera un token JWT a partir de la información de autenticación del usuario.
     */
    public String generateToken(Authentication authentication) {
        String username = authentication.getName();
        Date currentDate = new Date();
        Date expireDate = new Date(currentDate.getTime() + jwtExpirationInMs);

        String token = Jwts.builder()
                .setSubject(username) // El email del usuario
                .setIssuedAt(new Date())
                .setExpiration(expireDate)
                .signWith(key(), SignatureAlgorithm.HS512) // Firma con nuestra clave secreta
                .compact();
        return token;
    }

    /**
     * Obtiene el email (username) del token JWT.
     */
    public String getUsernameFromJWT(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    /**
     * Valida el token JWT.
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key()).build().parse(token);
            return true;
        } catch (MalformedJwtException ex) {
            System.out.println("JWT no válido: " + ex.getMessage());
        } catch (ExpiredJwtException ex) {
            System.out.println("JWT expirado: " + ex.getMessage());
        } catch (UnsupportedJwtException ex) {
            System.out.println("JWT no soportado: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println("Cadena JWT vacía: " + ex.getMessage());
        } catch (Exception ex) {
            System.out.println("Error de firma/parsing: " + ex.getMessage());
        }
        return false;
    }
}