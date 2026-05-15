package com.becs.service_catalogo.controller;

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

import com.becs.service_catalogo.model.Producto;
import com.becs.service_catalogo.service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos")
public class ProductoController 
{
     @Autowired
     private ProductoService productoService;

     @GetMapping
     public List<Producto> listarProducts()
     {
        return productoService.listarProductos();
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

<<<<<<< HEAD
     
=======
     @PutMapping("/{id}")
     public ResponseEntity<Producto> actualizar(@PathVariable Long id, @Valid @RequestBody Producto producto) 
     {
      Producto existente = productoService.buscarporId(id).orElse(null);

      if (existente == null) 
      {
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }

      producto.setId(id);

      return new ResponseEntity<>(productoService.guardar(producto), HttpStatus.OK);
     }
>>>>>>> 825359f935bb9652e7a3fb2f257d99ece2c4cb56
}
