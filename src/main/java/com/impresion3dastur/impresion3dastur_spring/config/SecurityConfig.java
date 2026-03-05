package com.impresion3dastur.impresion3dastur_spring.config;

import com.impresion3dastur.impresion3dastur_spring.security.JwtAuthenticationEntryPoint;
import com.impresion3dastur.impresion3dastur_spring.security.JwtAuthenticationFilter;
import com.impresion3dastur.impresion3dastur_spring.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JwtAuthenticationEntryPoint authenticationEntryPoint;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter();
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder);
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                // Añadir el manejador de excepciones para el 401
                .exceptionHandling()
                .authenticationEntryPoint(authenticationEntryPoint)
                .and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeRequests()

                // Permitir acceso a los endpoints de autenticación (Login/Registro)
                .antMatchers("/api/auth/**").permitAll()

                // ⬅️ CAMBIO CRUCIAL: Permite que el navegador cargue la página /login y sus estilos.
                .antMatchers("/login", "/css/**", "/js/**", "/images/**").permitAll()

                // Permitir acceso al controlador de prueba de seguridad
                .antMatchers("/test/security/**").permitAll()

                // Rutas de Thymeleaf que deben seguir siendo públicas
                .antMatchers("/clientes/**", "/empleados/**", "/tiendas/**", "/").permitAll()

                // Cualquier otra petición requiere autenticación
                .anyRequest().authenticated();

        // CRUCIAL: Añadir el filtro JWT antes que el filtro de autenticación por defecto
        http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}