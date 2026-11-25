package com.becs.service_usuarios_auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_usuarios_auth.dto.AuthRequest;
import com.becs.service_usuarios_auth.model.Usuario;
import com.becs.service_usuarios_auth.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Autenticacion", description = "Endpoints para registro y login de usuarios")
public class AuthController 
{
    @Autowired
    private AuthService authService;

    
    @Operation(summary = "Registrar un nuevo usuario", description = "Guarda el usuario con password encriptada")
    @PostMapping("/registrar")
    public ResponseEntity<String> registrar(@RequestBody Usuario usuario)
    {
        try
        {
            return ResponseEntity.status(HttpStatus.CREATED).body(authService.registrar(usuario));
        }
        catch (IllegalArgumentException e)
        {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
        catch (IllegalStateException e)
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @Operation(summary = "Iniciar sesion", description = "Retorna el Token JWT si las credenciales son validas")
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest request)
    {
        try
        {
            String token = authService.login(request.getUsername(), request.getPassword());
            return ResponseEntity.ok(token);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}
