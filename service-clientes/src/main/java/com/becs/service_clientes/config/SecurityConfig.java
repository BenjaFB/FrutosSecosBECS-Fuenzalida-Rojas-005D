package com.becs.service_clientes.config;
import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import io.jsonwebtoken.security.Keys;
@Configuration
public class SecurityConfig {

    @Value("${jwt.secret}")
    private String secreto;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/clientes-service/v3/api-docs"
                        ).permitAll()

                        // listados completos: solo personal
                        .requestMatchers(HttpMethod.GET, "/api/v1/clientes", "/api/v1/clientes/direcciones/**")
                        .hasAnyAuthority("ADMIN", "OWNER")

                        // un cliente puede ver su propio registro (el controller verifica
                        // que el correo del token coincida)
                        .requestMatchers(HttpMethod.GET, "/api/v1/clientes/**")
                        .hasAnyAuthority("CLIENTE", "STAFF", "ADMIN", "OWNER")

                        .requestMatchers(HttpMethod.POST, "/api/v1/clientes/**")
                        .hasAnyAuthority("CLIENTE", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/clientes/**"
                        ).hasAnyAuthority("CLIENTE", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/v1/clientes/**"
                        ).hasAnyAuthority("CLIENTE", "ADMIN", "OWNER")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/clientes/**"
                        ).hasAnyAuthority("ADMIN", "OWNER")

                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(
                                        jwtAuthConverter()
                                )
                        )
                )
                .build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthConverter() {

        JwtGrantedAuthoritiesConverter converter =
                new JwtGrantedAuthoritiesConverter();

        converter.setAuthoritiesClaimName("roles");
        converter.setAuthorityPrefix("");

        JwtAuthenticationConverter jwtConverter =
                new JwtAuthenticationConverter();

        jwtConverter.setJwtGrantedAuthoritiesConverter(converter);

        return jwtConverter;
    }

    @Bean
    public JwtDecoder jwtDecoder() {

        SecretKey key = Keys.hmacShaKeyFor(
                secreto.getBytes(StandardCharsets.UTF_8)
        );

        return NimbusJwtDecoder
                .withSecretKey(key)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }
}
