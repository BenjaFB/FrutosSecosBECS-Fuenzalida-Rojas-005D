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

import com.becs.service_catalogo.model.UnidadMedida;
import com.becs.service_catalogo.repository.UnidadMedidaRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos/medidas")
@Tag(name = "medidas", description = "Operaciones relacionadas a las medidas")
@CrossOrigin(origins = "*") 
public class UnidadMedidaController 
{
    @Autowired
    private UnidadMedidaRepository unidadMedidaRepository;

    @Operation(summary = "Obtener todos las medidas", description = "Retorna una lista con todos las medidas")
    @GetMapping
    public List<UnidadMedida> listar()
    {
        return unidadMedidaRepository.findAll();
    }

    @Operation(summary = "Publicar una nueva medida", description = "Guarda una nueva medida en la base de datos")
    @PostMapping
    public UnidadMedida crearMedida(@Valid @RequestBody UnidadMedida unidadMedida)
    {
        return unidadMedidaRepository.save(unidadMedida);
    }

    @Operation(summary = "Actualizar la categoria por el id", description = "Va a retornar una medida especifica actualizada")
    @PutMapping("/{id}")
    public ResponseEntity<UnidadMedida> actualizar(@PathVariable Long id, @Valid @RequestBody UnidadMedida unidadMedida) 
    {
    UnidadMedida existente = unidadMedidaRepository.findById(id).orElse(null);
    if (existente == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    unidadMedida.setId(id);
    return new ResponseEntity<>(unidadMedidaRepository.save(unidadMedida), HttpStatus.OK);
    }
}
