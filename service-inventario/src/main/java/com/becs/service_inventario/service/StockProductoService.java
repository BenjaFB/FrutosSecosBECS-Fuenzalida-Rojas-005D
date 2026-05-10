package com.becs.service_inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.becs.service_inventario.model.StockProducto;
import com.becs.service_inventario.repository.StockProductoRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
@Validated
public class StockProductoService 
{
    @Autowired
    private StockProductoRepository stockProductoRepository;

    public List<StockProducto> listarTodos()
    {
        return stockProductoRepository.findAll();
    }

    public Optional<StockProducto> buscarPorid(Long id)
    {
        return stockProductoRepository.findById(id);
    }

    @Transactional
    public StockProducto guardar(@Valid StockProducto stockProducto)
    {
        if(stockProducto.getStockMinimo() >= stockProducto.getStockMaximo())
        {
            throw new RuntimeException("El stock minimo tiene que ser menor al maximo");
        }
        return stockProductoRepository.save(stockProducto);
    }

    public void eliminar(Long id)
    {
        stockProductoRepository.deleteById(id);
    }
}
