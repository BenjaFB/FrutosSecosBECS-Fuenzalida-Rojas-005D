package com.becs.service_usuarios_auth.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_usuarios_auth.model.Usuario;
import com.becs.service_usuarios_auth.service.AuthService;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController 
{
    @Autowired
    private AuthService authService; 

    @GetMapping("/usuarios")
    public ResponseEntity<?> listarUsuarios()
    {
        List<Usuario> userList = authService.listarUsuarios();

        if(!userList.isEmpty())
        {
            return new ResponseEntity<>(userList, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
