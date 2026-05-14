package com.becs.service_clientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_clientes.model.Direccion;
import com.becs.service_clientes.repository.DireccionRepository;

@RestController
@RequestMapping("/clientes/direcciones")
public class DireccionController 
{
    @Autowired
    private DireccionRepository direccionRepository;

    @GetMapping
    public List<Direccion> listar()
    {
        return direccionRepository.findAll();
    }

    @PostMapping
    public Direccion crear(@RequestBody  Direccion direccion)
    {
        return direccionRepository.save(direccion);
    }
}
