package com.becs.service_inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.reactive.function.client.WebClient;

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
    @Autowired
    private WebClient.Builder webClientBuilder;

    public List<StockProducto> listarTodos()
    {
        return stockProductoRepository.findAll()
               .stream()
               .map(this::obtenerDatosProducto)
               .toList();
    }

    public StockProducto buscarPorId(Long id)
    {
        return stockProductoRepository.findById(id)
                .map(this::obtenerDatosProducto)
                .orElse(null);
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

        if(stockProducto.getProductoId() != null){
            Object datosProducto = webClientBuilder.build()
                .get()
                .uri("http://localhost:8082/api/v1/productos/" + stockProducto.getProductoId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
            
            if(datosProducto == null){
                throw new RuntimeException("El producto con Id" + stockProducto.getProductoId() + " no existe");
            }
            stockProducto.setDatosProducto(datosProducto);
        }
        return stockProductoRepository.save(stockProducto);
    }

    public void eliminar(Long id)
    {
        stockProductoRepository.deleteById(id);
    }

    private StockProducto obtenerDatosProducto(StockProducto stockProducto){
        if(stockProducto.getProductoId() != null)
        {
            try{
                Object producto = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8082/api/v1/productos/" + stockProducto.getProductoId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                
                    stockProducto.setDatosProducto(producto);
            } catch(Exception e){
                stockProducto.setDatosProducto("La informacion del producto no esta disponible");
            }
        }
        return stockProducto;
    }
}
