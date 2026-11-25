package com.becs.service_catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_catalogo.model.Categoria;
import com.becs.service_catalogo.repository.CategoriaRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos/categorias")
@Tag(name = "Categorias", description = "Operaciones relacionadas a las categorias")
@CrossOrigin(origins = "*") 
public class CategoriaController 
{
    @Autowired
    private CategoriaRepository categoriaRepository;

    @Operation(summary = "Obtener todos las categorias", description = "Retorna una lista con todos las categorias")
    @GetMapping
    public List<Categoria> listar()
    {
        return categoriaRepository.findAll();
    }
    
    @Operation(summary = "Publicar una nueva categoria", description = "Guarda una nueva categoria en la base de datos")
    @PostMapping
    public Categoria crearCategoria(@Valid @RequestBody Categoria categoria)
    {
        return categoriaRepository.save(categoria);
    }

    @Operation(summary = "Actualizar la categoria por el id", description = "Va a retornar una categoria especifica actualizada")
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizar(@PathVariable Long id, @Valid @RequestBody Categoria categoria) 
    {
    Categoria existente = categoriaRepository.findById(id).orElse(null);

    if (existente == null) 
    {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    categoria.setId(id);
    return new ResponseEntity<>(categoriaRepository.save(categoria), HttpStatus.OK);
    }
}