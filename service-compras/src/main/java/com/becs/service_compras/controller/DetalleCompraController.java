package com.becs.service_compras.controller;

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

import com.becs.service_compras.model.DetalleCompra;
import com.becs.service_compras.service.OrdenDeCompraService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/compras/detalles")
@Tag(name = "detalles", description = "Operaciones relacionadas a los detalles de las compras")
@CrossOrigin(origins = "*")
public class DetalleCompraController 
{
    @Autowired
    OrdenDeCompraService ordenDeCompraService;

    @Operation(summary = "Obtener todos los detalles", description = "Retorna una lista con los detalles")
    @GetMapping
    public List<DetalleCompra> listarDetalles()
    {
        return ordenDeCompraService.listarDetalles();
    }

    @Operation(summary = "Obtener detalle por id", description = "Retornara un detalle especifico")
    @GetMapping("/{id}")
    public ResponseEntity<DetalleCompra>buscarPorId(@PathVariable Long id)
    {
        return ordenDeCompraService.buscarDetallePorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina un detalle por el id", description = "Eliminara el detalle seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalle(@PathVariable Long id)
    {
        ordenDeCompraService.eliminarDetalle(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publicar un nuevo detalle", description = "Guardara un nuevo detalle en la base de datos")
    @PostMapping
    public ResponseEntity<DetalleCompra>guardarDetalle(@Valid @RequestBody DetalleCompra detalle)
    {
        return ResponseEntity.ok(ordenDeCompraService.guardarDetalle(detalle));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleCompra> actualizarDetalle(@PathVariable Long id, @RequestBody DetalleCompra detalle)
    {
        DetalleCompra existente = ordenDeCompraService.buscarDetallePorId(id).orElse(null);

        if(existente == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        detalle.setId(id);
        return new ResponseEntity<>(ordenDeCompraService.actualizarDetalle(id, detalle), HttpStatus.OK);
    }
}
