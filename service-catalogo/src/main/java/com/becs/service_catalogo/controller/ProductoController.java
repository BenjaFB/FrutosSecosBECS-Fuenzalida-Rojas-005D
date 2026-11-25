package com.becs.service_catalogo.controller;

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

import com.becs.service_catalogo.model.Producto;
import com.becs.service_catalogo.service.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos")
@Tag(name = "Productos", description = "Operaciones relacionadas a los productos")
@CrossOrigin(origins = "*") 
public class ProductoController 
{
     @Autowired
     private ProductoService productoService;

     @Operation(summary = "Obtener todos los productos", description = "Retorna una lista con todos los productos")
     @GetMapping
     public List<Producto> listarProducts()
     {
        return productoService.listarProductos();
     }

     @Operation(summary = "Obtener el producto por el id", description = "Va a retornar un producto especifico")
     @GetMapping("/{id}")
     public ResponseEntity<Producto> obtener(@PathVariable Long id)
     {
        return productoService.buscarporId(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
     }

     @Operation(summary = "Publicar un nuevo producto", description = "Guarda un nuevo producto en la base de datos")
     @PostMapping
     public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto)
     {
         return ResponseEntity.ok(productoService.guardar(producto));
     }

     @Operation(summary = "Elimina un producto con el Id", description = "Va a eliminar el producto seleccionado de la base de datos")
     @DeleteMapping("/{id}")
     public ResponseEntity<Void> eliminar(@Valid @PathVariable Long id)
     {
       productoService.eliminar(id);
       return ResponseEntity.noContent().build();

     }
     
     @Operation(summary = "Actualizar el producto por el id", description = "Va a retornar un producto especifico actualizado")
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
}
