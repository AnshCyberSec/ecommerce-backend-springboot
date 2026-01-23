package com.ecom.product.config;

import com.ecom.product.security.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        //  PUBLIC AUTH APIs
                        .requestMatchers("/api/path/**").permitAll()

                        //  PUBLIC CATEGORY APIs (GET only)
                        .requestMatchers(HttpMethod.GET, "/api/categories/**").permitAll()

                        //  PUBLIC PRODUCT APIs (GET only)
                        .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()

                        //  EVERYTHING ELSE NEEDS AUTH
                        .anyRequest().authenticated()
                )
                .addFilterBefore(
                        jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
