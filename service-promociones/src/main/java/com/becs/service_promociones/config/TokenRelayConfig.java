package com.becs.service_promociones.config;

import org.springframework.boot.web.reactive.function.client.WebClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.reactive.function.client.ClientRequest;

/**
 * Reenvía el token JWT de la petición original en las llamadas a otros microservicios.
 *
 * Sin esto, cuando este servicio consulta a otro con WebClient (por ejemplo, pedidos
 * pidiendo los datos del cliente), la llamada viaja sin la cabecera Authorization y el
 * otro servicio responde 401. Se aplica a todos los WebClient creados desde el
 * WebClient.Builder que entrega Spring Boot.
 */
@Configuration
public class TokenRelayConfig {

    @Bean
    public WebClientCustomizer reenviarTokenJwt() {
        return builder -> builder.filter((request, next) -> {
            String token = tokenDeLaPeticionActual();
            if (token == null || request.headers().containsKey(HttpHeaders.AUTHORIZATION)) {
                return next.exchange(request);
            }
            ClientRequest conToken = ClientRequest.from(request)
                    .header(HttpHeaders.AUTHORIZATION, token)
                    .build();
            return next.exchange(conToken);
        });
    }

    private static String tokenDeLaPeticionActual() {
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes atributos) {
            return atributos.getRequest().getHeader(HttpHeaders.AUTHORIZATION);
        }
        return null;
    }
}
