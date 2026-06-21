package com.becs.api_gateway.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.nio.charset.StandardCharsets;

@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config>
{
    @Value("${jwt.secret}")
    private String secreto;
    public AuthenticationFilter()
    {
        super(Config.class);
    }

    public static class Config
    {
        //Configuracion adicional
    }
    @Override
    public GatewayFilter apply (Config config)
    {
        return(exchange, chain) ->
        {
            //1 Obtener cabecera
            String authHeader = exchange.getRequest().getHeaders().getFirst(org.springframework.http.HttpHeaders.AUTHORIZATION);

            //2 Validar que exista y tenga formato "bearer"
            if(authHeader == null || !authHeader.startsWith("Bearer "))
            {
                return onError(exchange, "Token faltante o formato invalido", HttpStatus.UNAUTHORIZED);
            }

            //3 Extraer Token(Quitando bearer)
            String token = authHeader.substring(7);

            try
            {
                //4 Validar El token con la firma
                Jwts.parserBuilder()
                    .setSigningKey(Keys.hmacShaKeyFor(secreto.getBytes(StandardCharsets.UTF_8)))
                    .build()
                    .parseClaimsJws(token);
            }
            catch(Exception e)
            {
                //Si el token expiro o la firma no coincide
                return onError(exchange, "Token invalido o expirado", HttpStatus.UNAUTHORIZED);
            }
            //5 si todo esta bien , continuar
            return chain.filter(exchange);
        };
    }
    public Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus)
    {
        exchange.getResponse().setStatusCode(httpStatus);
        //Aqui puede escribirse un mensaje de err custom
        return exchange.getResponse().setComplete();
    }
}
