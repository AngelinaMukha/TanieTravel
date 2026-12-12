package com.tanietravel.tanie_travel_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.ignoringRequestMatchers(
                        "/api/travel-requests",
                        "/api/travel-requests/**"
                ))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/hotels/**",
                                "/api/offers/**",
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/v3/api-docs",
                                "/api/catalog/**",
                                "/api/demo/users/**",
                                "/api/travel-requests",
                                "/api/travel-requests/**",
                                "/v3/api-docs/**").permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}