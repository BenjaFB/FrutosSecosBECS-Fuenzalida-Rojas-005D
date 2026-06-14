package com.becs.service_compras.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/compras/detalles")
@Tag(name = "Detalles", description = "Detalles relacionados a las compras del local")
public class DetalleCompraController 
{
    @Autowired
    private OrdenDeCompraService compraService;

    @Operation(summary = "Va a mostrar todos los detalles de compras", description = "Retorna una lista con todos los detalles de compras")
    @GetMapping
    public List<DetalleCompra> listarDetallesCompra() {
        return compraService.listarDetalles();
    }

    @Operation(summary = "Obtener un detalle de compra con el Id", description = "Va a mostrar un detalle de compra específico de la base de datos")
    @GetMapping("/{id}")
    public ResponseEntity<DetalleCompra> buscarDetalleCompra(@PathVariable Long id) {
        return compraService.buscarDetallePorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina un detalle de compra con el Id", description = "Va a eliminar el detalle de compra seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalleCompra(@PathVariable Long id) {
        compraService.eliminarDetalle(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publicar un nuevo detalle de compra", description = "Guarda un nuevo detalle junto a su orden de compra")
    @PostMapping
    public ResponseEntity<DetalleCompra> guardarDetalleCompra(@Valid @RequestBody DetalleCompra detalleCompra) {
        return ResponseEntity.ok(compraService.guardarDetalleCompra(detalleCompra));
    }
    
    @Operation(summary = "Actualizar el detalle de compra por el id", description = "Va a retornar un detalle de compra específico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<DetalleCompra> actualizarDetalleCompra(@PathVariable Long id, @Valid @RequestBody DetalleCompra detalleCompra) 
    {
        return compraService.buscarDetallePorId(id)
                .map(existente -> {
                    detalleCompra.setId(id);
                    if (detalleCompra.getOrdenDeCompra() != null && existente.getOrdenDeCompra() != null) {
                        detalleCompra.getOrdenDeCompra().setId(existente.getOrdenDeCompra().getId());
                    }
                    DetalleCompra guardado = compraService.guardarDetalleCompra(detalleCompra);
                    return new ResponseEntity<>(guardado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
