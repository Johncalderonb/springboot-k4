package com.k4.proyecto_k4.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
    private final JwtFilter jwtFilter;

    //Permite que el frontend (Live Server en el puerto 5500) consuma la API
    @Bean
    public CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration config=new CorsConfiguration();
        //Origenes permitidos: Live Server (local) y el dominio publico de Railway (Swagger y frontend desplegado)
        config.setAllowedOrigins(List.of(
                "http://127.0.0.1:5500",
                "http://localhost:5500",
                "https://empowering-happiness-production-d4e69078.up.railway.app"));
        config.setAllowedMethods(List.of("GET", "PUT", "PATCH", "DELETE", "POST", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source=new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        return http
                .cors(cors->cors.configurationSource(corsConfigurationSource()))
                //Desactivamos el CSRF porque la API rest va a trabajar no con sesiones ni formularios sino con JWT
                .csrf(csrf-> csrf.disable())
                //Le decimos a spring que no quiero sesiones.
                //cada request debe venir de forma autenticada usando el propio Json web token o JWT
                .sessionManagement(
                        session->
                                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                //Si todos los endpoints se encuentran protegidos entonces con cual me logeo?
                //aqui vamos a desproteger o configurar para que me permita entrar a ciertas api sin necesidad de auth
                .authorizeHttpRequests(auth->
                        auth.requestMatchers("/auth/login").permitAll()
                                //Permitir a swagger
                                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                                //Cors...
                                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                                .anyRequest().authenticated())
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
