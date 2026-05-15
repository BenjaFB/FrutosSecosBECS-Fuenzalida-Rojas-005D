package com.becs.service_catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_catalogo.model.Producto;
import com.becs.service_catalogo.service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController 
{
     @Autowired
     private ProductoService productoService;

     @GetMapping
     public List<Producto> listar()
     {
        return productoService.listarTodos();
     }

     @GetMapping("/{id}")
     public ResponseEntity<Producto> obtener(@PathVariable Long id)
     {
        return productoService.buscarporId(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
     }
     @PostMapping
     public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto)
     {
         return ResponseEntity.ok(productoService.guardar(producto));
     }

     @DeleteMapping("/{id}")
     public ResponseEntity<Void> eliminar(@Valid @PathVariable Long id)
     {
       productoService.eliminar(id);
       return ResponseEntity.noContent().build();

     }

     
}
