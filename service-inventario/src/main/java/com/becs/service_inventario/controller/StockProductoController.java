package com.becs.service_inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_inventario.model.StockProducto;
import com.becs.service_inventario.service.StockProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/stock")
public class StockProductoController 
{
    @Autowired
    private StockProductoService stockProductoService;

    @GetMapping
    public List<StockProducto> listarTodos()
    {
        return stockProductoService.listarTodos();
    }

    @GetMapping("/{id}")
    public StockProducto buscarPorId(@PathVariable Long id)
    {
        return stockProductoService.buscarPorId(id); 
    }

    @PostMapping
    public StockProducto crear(@Valid @RequestBody StockProducto stockProducto)
    {
        return stockProductoService.guardar(stockProducto);
    }

}
