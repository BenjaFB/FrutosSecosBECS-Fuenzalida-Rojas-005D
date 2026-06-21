package com.becs.service_promociones.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${spring.mvc.cors.allowed-origins}")
    private String allowedOrigins;

    @Value("${spring.mvc.cors.allowed-methods}")
    private String allowedMethods;

    @Value("${spring.mvc.cors.allowed-headers}")
    private String allowedHeaders;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(allowedOrigins.trim())
                .allowedMethods(allowedMethods.trim().split("\s*,\s*"))
                .allowedHeaders(allowedHeaders.trim());
    }
}
