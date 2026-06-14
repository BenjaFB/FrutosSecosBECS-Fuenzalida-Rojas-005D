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

import com.becs.service_compras.model.OrdenDeCompra;
import com.becs.service_compras.service.OrdenDeCompraService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("compras")
@Tag(name = "compras", description = "Metodos relacionados a las compras del local")
@CrossOrigin(origins = "*")
public class OrdenDeCompraController 
{
@Autowired
    private OrdenDeCompraService compraService;

    @Operation(summary = "Va a mostrar todas las órdenes de compras", description = "Retorna una lista con todas las órdenes de compras")
    @GetMapping
    public List<OrdenDeCompra> listarOrdenes() 
    {
        return compraService.listarOrdenes();
    }

    @Operation(summary = "Obtener una orden de compra con el Id", description = "Va a mostrar una orden de compra específica de la base de datos")
    @GetMapping("/{id}")
    public ResponseEntity<OrdenDeCompra> buscarPorId(@PathVariable Long id) {
        return compraService.buscarOrdenPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina una orden de compra con el Id", description = "Va a eliminar la orden de compra seleccionada de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarOrden(@PathVariable Long id) {
        compraService.eliminarOrden(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publica una nueva orden de compra", description = "Guarda una nueva orden de compra en la base de datos")
    @PostMapping
    public ResponseEntity<OrdenDeCompra> guardarOrden(@Valid @RequestBody OrdenDeCompra orden) {
        return ResponseEntity.ok(compraService.guardarOrden(orden));
    }

    @Operation(summary = "Actualizar la orden de compra por el id", description = "Va a retornar una orden de compra específica actualizada")
    @PutMapping("/{id}")
    public ResponseEntity<OrdenDeCompra> actualizar(@PathVariable Long id, @RequestBody OrdenDeCompra orden) {
        OrdenDeCompra existente = compraService.buscarOrdenPorId(id).orElse(null);
        
        if (existente == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        orden.setId(id);
        return new ResponseEntity<>(compraService.guardarOrden(orden), HttpStatus.OK);
    }
}
