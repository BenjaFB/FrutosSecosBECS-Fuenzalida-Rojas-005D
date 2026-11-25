package com.becs.service_inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_inventario.model.StockProducto;
import com.becs.service_inventario.service.StockProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/stock")
@Tag(name = "stock", description = "Operaciones relacionadas a los stock de los productos")
@CrossOrigin(origins = "*") 
public class StockProductoController 
{
    @Autowired
    private StockProductoService stockProductoService;

    @Operation(summary = "Obtener todos los stocks", description = "Retorna una lista con todos los stock de los productos")
    @GetMapping
    public List<StockProducto> listarTodos()
    {
        return stockProductoService.listarTodos();
    }

    @Operation(summary = "Obtener el stock por el id", description = "Va a retornar un stock especifico")
    @GetMapping("/{id}")
    public StockProducto buscarPorId(@PathVariable Long id)
    {
        return stockProductoService.buscarPorId(id); 
    }

    @Operation(summary = "Publicar un nuevo stock", description = "Guarda un nuevo stock en la base de datos")
    @PostMapping
    public StockProducto crear(@Valid @RequestBody StockProducto stockProducto)
    {
        return stockProductoService.guardar(stockProducto);
    }

    @Operation(summary = "Actualizar el stock por el id", description = "Va a retornar un stock especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<StockProducto> actualizar(@PathVariable Long id, @Valid @RequestBody StockProducto stockProducto) 
    {
        StockProducto existente = stockProductoService.buscarPorId(id);
    if (existente == null) 
    {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
        stockProducto.setId(id);
        return new ResponseEntity<>(stockProductoService.guardar(stockProducto), HttpStatus.OK);
    }
}
