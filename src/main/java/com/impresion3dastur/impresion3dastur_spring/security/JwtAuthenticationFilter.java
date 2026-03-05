package com.impresion3dastur.impresion3dastur_spring.security;

import com.impresion3dastur.impresion3dastur_spring.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// No usamos @Component aquí, lo definiremos como @Bean en SecurityConfig
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1. Obtener el token de la cabecera de la petición (Bearer Token)
        String token = getJwtFromRequest(request);

        // 2. Validar el token y autenticar
        if (StringUtils.hasText(token) && tokenProvider.validateToken(token)) {
            // Obtener el nombre de usuario (email) del token
            String username = tokenProvider.getUsernameFromJWT(token);

            // Cargar los detalles del usuario y sus permisos (Roles)
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

            // Crear el objeto de autenticación de Spring Security
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities());

            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            // Establecer la autenticación en el contexto de seguridad
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }

        filterChain.doFilter(request, response);
    }

    // Método de ayuda para extraer el JWT del header "Authorization"
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        // Comprueba si el header existe y empieza por "Bearer "
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // Devuelve solo el token (sin "Bearer ")
        }
        return null;
    }
}