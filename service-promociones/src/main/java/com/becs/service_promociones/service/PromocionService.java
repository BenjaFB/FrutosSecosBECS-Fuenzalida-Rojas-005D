package com.becs.service_promociones.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.becs.service_promociones.model.ProductoPromocion;
import com.becs.service_promociones.model.Promocion;
import com.becs.service_promociones.repository.ProductoPromocionRepository;
import com.becs.service_promociones.repository.PromocionRepository;

import jakarta.transaction.Transactional;

@Service
public class PromocionService 
{
    @Autowired
    private PromocionRepository promocionRepository;
    @Autowired 
    private ProductoPromocionRepository productoPromocionRepository;
    @Autowired
    private WebClient.Builder webClientBuilder;

    public List<Promocion> listarPromociones()
    {
        return promocionRepository.findAll();
    }

    public List<ProductoPromocion> listarProductosPromocion()
    {
    return productoPromocionRepository.findAll()
            .stream()
            .map(this::obtenerDatosProducto)
            .toList();
    }

    public Optional<Promocion> buscarPromocionPorId(Long id)
    {
        return promocionRepository.findById(id);
    }

    public Optional<ProductoPromocion> buscarProductoPromocionPorId(Long id)
    {
    return productoPromocionRepository.findById(id)
            .map(this::obtenerDatosProducto);
    }

    public void eliminarPromocion(Long id)
    {
        promocionRepository.deleteById(id);
    }

    public void eliminarProductoPromocion(Long id)
    {
        productoPromocionRepository.deleteById(id);
    }

    @Transactional
    public Promocion guardarPromocion(Promocion promocion)
    {
        return promocionRepository.save(promocion);
    }

    @Transactional
    public ProductoPromocion guardarProductoPromocion(ProductoPromocion productoPromocion) 
    {
        if (productoPromocion.getProductoId() != null) 
        {
            Object datosProducto = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8082/api/v1/productos/" + productoPromocion.getProductoId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
            if (datosProducto == null) 
            {
                throw new RuntimeException("Producto no encontrado");
            }
            productoPromocion.setDatosProducto(datosProducto);
        }

        if (productoPromocion.getPromocion() != null) 
        {
            Promocion promocion = productoPromocion.getPromocion();
            productoPromocion.setPromocion(promocion);
        }
        return productoPromocionRepository.save(productoPromocion);
    }

    private ProductoPromocion obtenerDatosProducto(ProductoPromocion productoPromocion)
    {
        if (productoPromocion.getProductoId() != null) {
            try {
                Object producto = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8082/api/v1/productos/" + productoPromocion.getProductoId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                productoPromocion.setDatosProducto(producto);
            } catch (Exception e) {
                productoPromocion.setDatosProducto("Información del producto no disponible");
            }
        }
        return productoPromocion;
    }

    @Transactional
    public ProductoPromocion actualizarProductoPromocion(Long id, ProductoPromocion productoPromocionActualizado)
    {
    ProductoPromocion existente = productoPromocionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("ProductoPromocion no encontrado"));
    
            existente.setProductoId(productoPromocionActualizado.getProductoId());
    existente.setCantidadMinima(productoPromocionActualizado.getCantidadMinima());

    if (productoPromocionActualizado.getPromocion() == null)
    {
        throw new RuntimeException("Debe tener una promoción");
    }

    Promocion promocionRecibida = productoPromocionActualizado.getPromocion();
    Promocion promocionExistente;

    if (existente.getPromocion() != null)
    {
        promocionExistente = existente.getPromocion();
    }
    else
    {
        promocionExistente = new Promocion();
    }
    promocionExistente.setNombre(promocionRecibida.getNombre());
    promocionExistente.setDescripcion(promocionRecibida.getDescripcion());
    promocionExistente.setTipoDescuento(promocionRecibida.getTipoDescuento());
    promocionExistente.setValorDescuento(promocionRecibida.getValorDescuento());
    promocionExistente.setFechaInicio(promocionRecibida.getFechaInicio());
    promocionExistente.setFechaTermino(promocionRecibida.getFechaTermino());
    promocionExistente.setActivo(promocionRecibida.getActivo());
    existente.setPromocion(promocionExistente);
    return productoPromocionRepository.save(existente);
    }
}
