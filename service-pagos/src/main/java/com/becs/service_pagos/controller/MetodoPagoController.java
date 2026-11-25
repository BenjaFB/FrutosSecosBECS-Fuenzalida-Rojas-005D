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

import com.becs.service_pagos.model.MetodoPago;
import com.becs.service_pagos.service.PagosService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/pagos/metodos")
@Tag(name = "Pagos", description = "Operaciones relacionadas a los metodos de pago")
@CrossOrigin("*")
public class MetodoPagoController 
{
    @Autowired
    private PagosService pagosService;


    @Operation(summary = "Obtener todos los metodos de pago", description = "Retorna una lista con todos los metodos de pago")
    @GetMapping
    public List<MetodoPago> listar()
    {
        return pagosService.listarTodosLosMetodos();
    }

    @Operation(summary = "Obtener el metodo por el id", description = "Va a retornar un metodo especifico")
    @GetMapping("/{id}")
    public ResponseEntity<MetodoPago> buscarporID(@Valid @PathVariable Long id)
    {
        return pagosService.buscarMetodoPagoPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Ingresar un nuevo metodo de pago", description = "Guarda un nuevo metodo de pago en la base de datos")
    @PostMapping
    public ResponseEntity<MetodoPago> crear(@Valid @RequestBody MetodoPago metodoPago)
    {
        return ResponseEntity.ok(pagosService.guardarMetodo(metodoPago));
    }

    @Operation(summary = "Elimina un metodo de pago con el Id", description = "Va a eliminar el metodo de pago seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Valid @PathVariable Long id)
    {
        pagosService.eliminarMetodo(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Actualizar el metodo de pago por el id", description = "Va a retornar un metodo de  pago especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<MetodoPago> actualizar(@PathVariable Long id, @RequestBody MetodoPago metodoPago) 
    {
        MetodoPago existente = pagosService.buscarMetodoPagoPorId(id).orElse(null);
        if (existente == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    metodoPago.setId(id);
    return new ResponseEntity<>(pagosService.guardarMetodo(metodoPago), HttpStatus.OK);
    }
}
