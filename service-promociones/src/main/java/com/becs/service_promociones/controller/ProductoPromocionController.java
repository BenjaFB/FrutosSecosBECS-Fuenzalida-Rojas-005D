package com.becs.service_promociones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_promociones.model.ProductoPromocion;
import com.becs.service_promociones.service.PromocionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/promociones/productos")
@Tag(name = "Productos con promociones", description = "Operacion relacionadas a promociones unidas a productos")
@CrossOrigin(origins = "*")
public class ProductoPromocionController 
{
    @Autowired
    PromocionService promocionService;

    @Operation(summary = "Va a mostrar todos los promocion/producto", description = "Retrona una lista con todos los promocion/producto")
    @GetMapping
    public List<ProductoPromocion> listarProductosPromocion()
    {
        return promocionService.listarProductosPromocion();
    }

    @Operation(summary = "Obtener un promocion/producto con el Id", description = "Va a mostrar un promocion/producto especifico de la base de datos")
    @GetMapping("/{id}")
    public ResponseEntity<ProductoPromocion> buscarProductoPromocion(@PathVariable Long id)
    {
        return promocionService.buscarProductoPromocionPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina un promocion/producto con el Id", description = "Va a eliminar el promocion/producto seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProductoPromocion(@PathVariable Long id)
    {
        promocionService.eliminarProductoPromocion(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publicar un nuevo promocion/producto", description = "Guarda un nuevo promocion/producto en la base de datos")
    @PostMapping
    public ResponseEntity<ProductoPromocion> guardarProductoPromocion(@Valid @RequestBody ProductoPromocion productoPromocion)
    {
        return ResponseEntity.ok(promocionService.guardarProductoPromocion(productoPromocion));
    }
    
    @Operation(summary = "Actualizar el promocion/producto por el id", description = "Va a retornar un promocion/producto especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<ProductoPromocion> actualizarProductoPromocion(@PathVariable Long id, @Valid @RequestBody ProductoPromocion productoPromocion) 
    {
        ProductoPromocion existente = promocionService.buscarProductoPromocionPorId(id).orElse(null);

        if (existente == null) 
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        productoPromocion.setId(id);
        return new ResponseEntity<>(promocionService.actualizarProductoPromocion(id, productoPromocion), HttpStatus.OK);
    }
}
