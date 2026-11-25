package com.becs.service_compras.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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

import com.becs.service_compras.model.OrdenDeCompra;
import com.becs.service_compras.service.OrdenDeCompraService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/compras")
@Tag(name = "compras", description = "Operaciones relacionadas a las compras del local")
@CrossOrigin(origins = "*")
public class OrdenDeCompraController 
{
    @Autowired
    private OrdenDeCompraService ordenDeCompraService;

    @Operation(summary = "Obtener todos las ordenes", description = "Retorna una lista con las ordenes")
    @GetMapping
    public List<OrdenDeCompra> listarOrdenes()
    {
        return ordenDeCompraService.listarOrdenes();
    }

    @Operation(summary = "Obtener compra por id", description = "Retornara una orden especifica")
    @GetMapping("/{id}")
    public ResponseEntity<OrdenDeCompra> buscarPorId(@PathVariable Long id)
    {
        return ordenDeCompraService.buscarOrdenPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina una orden por el id", description = "Eliminara la orden seleccionada de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarOrden(@PathVariable Long id)
    {
        ordenDeCompraService.eliminarOrden(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publicar una nueva orden", description = "Guardara una nueva orden en la base de datos")
    @PostMapping
    public ResponseEntity<OrdenDeCompra> guardarOrden(@Valid @RequestBody OrdenDeCompra orden)
    {
        return ResponseEntity.ok(ordenDeCompraService.guardarOrden(orden));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdenDeCompra> actualizarOrden(@PathVariable Long id, @RequestBody OrdenDeCompra orden)
    {
    OrdenDeCompra existente = ordenDeCompraService.buscarOrdenPorId(id).orElse(null);

    if(existente == null){
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    orden.setId(id);
    return new ResponseEntity<>(ordenDeCompraService.guardarOrden(orden),HttpStatus.OK);
    }
}
