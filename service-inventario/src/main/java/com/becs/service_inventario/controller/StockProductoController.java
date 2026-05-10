package com.becs.service_inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_inventario.model.StockProducto;
import com.becs.service_inventario.repository.StockProductoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/stockProducto")
public class StockProductoController 
{
    @Autowired
    private StockProductoRepository stockProductoRepository;

    @GetMapping
    public List<StockProducto> listarTodos()
    {
        return stockProductoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<StockProducto> crearStock(@Valid @RequestBody StockProducto stockProducto)
    {
        return ResponseEntity.ok(stockProductoRepository.save(stockProducto));
    }
}
