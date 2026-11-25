package com.becs.service_pagos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_pagos.model.Pagos;
import com.becs.service_pagos.service.PagosService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/pagos")
@Tag(name = "Pagos", description = "Operaciones relacionadas a los pagos de los pedidos")
@CrossOrigin(origins = "*")
public class PagosController 
{
    @Autowired
    private PagosService pagosService;

    @Operation(summary = "Obtener todos los pagos", description = "Retorna una lista con todos los pagos")
    @GetMapping
    public List<Pagos> listar()
    {
        return pagosService.listarTodosLosPagos();
    }

    @Operation(summary = "Obtener el pago por el id", description = "Va a retornar un pago especifico")
    @GetMapping("/{id}")
    public ResponseEntity<Pagos> buscarporID(@Valid @PathVariable Long id)
    {
        return pagosService.buscarPagoPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Ingresar un nuevo pago", description = "Guarda un nuevo pago en la base de datos")
    @PostMapping
    public ResponseEntity<Pagos> crear(@Valid @RequestBody Pagos pago)
    {
        return ResponseEntity.ok(pagosService.guardarPago(pago));
    }
    
    @Operation(summary = "Elimina un pago con el Id", description = "Va a eliminar el pago seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Valid @PathVariable Long id)
    {
        pagosService.eliminarPago(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Actualizar el pago por el id", description = "Va a retornar un pago especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<Pagos> actualizar(@PathVariable Long id, @RequestBody Pagos pago) 
    {
        Pagos existente = pagosService.buscarPagoPorId(id).orElse(null);
        if (existente == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    pago.setId(id);
    return new ResponseEntity<>(pagosService.guardarPago(pago), HttpStatus.OK);
    }
}
