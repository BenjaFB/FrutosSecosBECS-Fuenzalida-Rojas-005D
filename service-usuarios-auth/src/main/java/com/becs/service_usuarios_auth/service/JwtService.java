package com.becs.service_usuarios_auth.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService 
{
    @Value("${jwt.secret}")
    private String secreto;
    // El token incluye el correo para que la web pueda buscar los datos del cliente
    public String generarToken(String username, String correo, List<String> roles)
    {
        

        long dosHorasMilisegundos = 1000L * 60 * 60 * 2;
        return Jwts.builder()
        .setSubject(username)
        .claim("roles", roles)
        .claim("correo", correo)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis()+ dosHorasMilisegundos))
        .signWith(Keys.hmacShaKeyFor(secreto.getBytes()),SignatureAlgorithm.HS256)
        .compact();
    }
}
