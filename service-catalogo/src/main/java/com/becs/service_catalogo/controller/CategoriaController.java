package com.becs.service_catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_catalogo.model.Categoria;
import com.becs.service_catalogo.repository.CategoriaRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos/categorias")
public class CategoriaController 
{
    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping
    public List<Categoria> listar()
    {
        return categoriaRepository.findAll();
    }

    @PostMapping
    public Categoria crearCategoria(@Valid @RequestBody Categoria categoria)
    {
        return categoriaRepository.save(categoria);
    }
}