package com.becs.service_catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_catalogo.model.UnidadMedida;
import com.becs.service_catalogo.repository.UnidadMedidaRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos/medidas")
public class UnidadMedidaController 
{
    @Autowired
    private UnidadMedidaRepository unidadMedidaRepository;
    @GetMapping
    public List<UnidadMedida> listar()
    {
        return unidadMedidaRepository.findAll();
    }
    @PostMapping
    public UnidadMedida crearMedida(@Valid @RequestBody UnidadMedida unidadMedida)
    {
        return unidadMedidaRepository.save(unidadMedida);
    }
}
