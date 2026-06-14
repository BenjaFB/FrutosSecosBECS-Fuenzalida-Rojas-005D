package com.becs.service_compras.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.becs.service_compras.model.DetalleCompra;
import com.becs.service_compras.model.OrdenDeCompra;
import com.becs.service_compras.repository.DetalleCompraRepository;
import com.becs.service_compras.repository.OrdenDeCompraRepository;

import jakarta.transaction.Transactional;

@Service
public class OrdenDeCompraService 
{
    @Autowired
    private OrdenDeCompraRepository ordenDeCompraRepository;
    @Autowired
    private DetalleCompraRepository detalleCompraRepository;
    @Autowired
    private WebClient.Builder webClientBuilder;

    public List<OrdenDeCompra> listarOrdenes()
    {
        return ordenDeCompraRepository.findAll()
        .stream()
        .map(this::obtenerDatosProveedor)
        .map(this::obtenerDatosStaff)
        .toList();
    }

    public List<DetalleCompra> listarDetalles()
    {
        return detalleCompraRepository.findAll()
            .stream()
            .map(this::obtenerDatosStaff)
            .map(this::obtenerDatosProducto)
            .toList();
    }

    public Optional<OrdenDeCompra> buscarOrdenPorId(Long id)
    {
        return ordenDeCompraRepository.findById(id)
        .map(this::obtenerDatosProveedor)
        .map(this::obtenerDatosStaff);
    }

    public Optional<DetalleCompra> buscarDetallePorId(Long id)
    {
    return detalleCompraRepository.findById(id)
            .map(this::obtenerDatosStaff)
            .map(this::obtenerDatosProducto);
    }

    public void eliminarOrden(Long id)
    {
        ordenDeCompraRepository.deleteById(id);
    }

    public void eliminarDetalle(Long id)
    {
        detalleCompraRepository.deleteById(id);
    }

    @Transactional
    public OrdenDeCompra guardarOrden(OrdenDeCompra orden) {
        if (orden.getIdProveedor() != null) {
            Object datosProveedor = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8084/proveedores/" + orden.getIdProveedor())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
            if (datosProveedor == null) {
                throw new RuntimeException("Proveedor no encontrado para la Orden");
            }
            orden.setDatosProveedor(datosProveedor);
        }

        if (orden.getIdStaff() != null) {
            Object datosStaff = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8087/empleados/" + orden.getIdStaff())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
            if (datosStaff == null) {
                throw new RuntimeException("Personal del Staff no encontrado para la Orden");
            }
            orden.setDatosStaff(datosStaff);
        }

        return ordenDeCompraRepository.save(orden);
    }

    @Transactional
    public DetalleCompra guardarDetalleCompra(DetalleCompra detalleCompra) {
        
        if (detalleCompra.getIdProducto() != null) 
        {
            Object datosProducto = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8082/productos/" + detalleCompra.getIdProducto())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
            if (datosProducto == null) {
                throw new RuntimeException("Producto no encontrado");
            }
            detalleCompra.setDatosProducto(datosProducto);
        }

        if (detalleCompra.getIdStaff() != null) 
        {
            Object datosStaff = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8087/empleados/" + detalleCompra.getIdStaff())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
            if (datosStaff == null) {
                throw new RuntimeException("Personal de Staff no encontrado");
            }
            detalleCompra.setDatosStaff(datosStaff);
        }

        if (detalleCompra.getOrdenDeCompra() != null) 
        {
            OrdenDeCompra orden = detalleCompra.getOrdenDeCompra();
            detalleCompra.setOrdenDeCompra(orden);
        }
        return detalleCompraRepository.save(detalleCompra);
    }
    
    
    private OrdenDeCompra obtenerDatosProveedor(OrdenDeCompra ordenDeCompra)
    {
        if (ordenDeCompra.getIdProveedor() != null) {
            try {
                Object proveedor = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8084/proveedores/" + ordenDeCompra.getIdProveedor())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                ordenDeCompra.setDatosProveedor(proveedor);
            } catch (Exception e) {
                ordenDeCompra.setDatosProveedor("Datos del proveedor no disponibles");
            }
        }
        return ordenDeCompra;
    }

    private OrdenDeCompra obtenerDatosStaff(OrdenDeCompra ordenDeCompra)
    {
        if (ordenDeCompra.getIdStaff() != null) {
            try {
                Object staff = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8087/empleados/" + ordenDeCompra.getIdStaff())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                ordenDeCompra.setDatosStaff(staff);
            } catch (Exception e) {
                ordenDeCompra.setDatosStaff("Datos del staff no disponibles");
            }
        }
        return ordenDeCompra;
    }

    private DetalleCompra obtenerDatosStaff(DetalleCompra detalleCompra)
    {
        if (detalleCompra.getIdStaff() != null) {
            try {
                Object staff = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8087/empleados/" + detalleCompra.getIdStaff())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                detalleCompra.setDatosStaff(staff);
            } catch (Exception e) {
                detalleCompra.setDatosStaff("Datos del staff no disponibles");
            }
        }
        return detalleCompra;
    }

    private DetalleCompra obtenerDatosProducto(DetalleCompra detalleCompra)
    {
        if (detalleCompra.getIdProducto() != null) {
            try {
                Object producto = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8082/productos/" + detalleCompra.getIdProducto())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                detalleCompra.setDatosProducto(producto);
            } catch (Exception e) {
                detalleCompra.setDatosProducto("Información del producto no disponible");
            }
        }
        return detalleCompra;
    }
}
