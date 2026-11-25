package com.becs.service_compras.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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
                .map(this::obtenerDatosProducto)
                .map(detalle -> {
                    if(detalle.getOrdenDeCompra() != null){
                        this.obtenerDatosProveedor(detalle.getOrdenDeCompra());
                        this.obtenerDatosStaff(detalle.getOrdenDeCompra());
                    }
                    return detalle;
                })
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
                .map(this::obtenerDatosProducto)
                .map(detalle -> {
                    if(detalle.getOrdenDeCompra() != null){
                        this.obtenerDatosProveedor(detalle.getOrdenDeCompra());
                        this.obtenerDatosStaff(detalle.getOrdenDeCompra());
                    }
                    return detalle;
                });
    }

    @Transactional
    public OrdenDeCompra guardarOrden(OrdenDeCompra orden)
    {
        if(orden.getProveedorId() != null){
            Object datosProveedor = webClientBuilder.build()
                .get()
                .uri("http://localhost:8084/api/v1/proveedores/" + orden.getProveedorId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
            
            if(datosProveedor == null){
                throw new RuntimeException("Proveedor no encontrado");
            }
            orden.setDatosProveedor(datosProveedor);
        }

        if(orden.getStaffId() != null){
            Object datosStaff = webClientBuilder.build()
                .get()
                .uri("http://localhost:8087/api/v1/empleados/" + orden.getStaffId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
            if(datosStaff == null){
                throw new RuntimeException("Personal de Staff no encontrado");
            }
            orden.setDatosStaff(datosStaff);
        }
        return ordenDeCompraRepository.save(orden);
    }
    
    @Transactional
    public DetalleCompra guardarDetalle(DetalleCompra detalle)
    {
        if(detalle.getProductoId() != null){
            Object datosProducto = webClientBuilder.build()
                .get()
                .uri("http://localhost:8082/api/v1/productos/" + detalle.getProductoId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
            if(datosProducto == null){
                throw new RuntimeException("Producto no encontrado");
            }
            detalle.setDatosProducto(datosProducto);
        }

        if(detalle.getOrdenDeCompra() != null ){
            OrdenDeCompra ordenNueva = detalle.getOrdenDeCompra();
            OrdenDeCompra ordenGuardada = guardarOrden(ordenNueva);

            detalle.setOrdenDeCompra(ordenGuardada);
        }
        return detalleCompraRepository.save(detalle);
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
    public DetalleCompra actualizarDetalle(Long id, DetalleCompra detalleActualizado)
    {
        DetalleCompra existente = detalleCompraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle de compra no encontrado"));
        
        existente.setProductoId(detalleActualizado.getProductoId());
        existente.setCantidad(detalleActualizado.getCantidad());
        existente.setPrecioUnitario(detalleActualizado.getPrecioUnitario());
        existente.setSubtotal(detalleActualizado.getSubtotal());

        if(detalleActualizado.getOrdenDeCompra() == null)
        {
            throw new RuntimeException("El detalle debe estar acoplado a una orden de compra");
        }

        OrdenDeCompra ordenRecibida = detalleActualizado.getOrdenDeCompra();
        OrdenDeCompra ordenExistente;

        if(existente.getOrdenDeCompra() != null)
        {
            ordenExistente = existente.getOrdenDeCompra();
        }
        else
        {
            ordenExistente = new OrdenDeCompra();
        }
        ordenExistente.setProveedorId(ordenRecibida.getProveedorId());
        ordenExistente.setStaffId(ordenRecibida.getStaffId());
        ordenExistente.setFecha(ordenRecibida.getFecha());
        ordenExistente.setEstado(ordenRecibida.isEstado());
        existente.setOrdenDeCompra(ordenExistente);

        return detalleCompraRepository.save(existente);
    }

    private DetalleCompra obtenerDatosProducto(DetalleCompra detalleCompra)
    {
        if (detalleCompra.getProductoId() != null) {
            try {
                Object producto = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8082/api/v1/productos/" + detalleCompra.getProductoId())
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

    private OrdenDeCompra obtenerDatosProveedor(OrdenDeCompra ordenDeCompra)
    {
        if (ordenDeCompra.getProveedorId() != null) {
            try {
                Object proveedor = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8084/api/v1/proveedores/" + ordenDeCompra.getProveedorId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                ordenDeCompra.setDatosProveedor(proveedor);
            } catch (Exception e) {
                ordenDeCompra.setDatosProveedor("Informacion del proveedor no disponible");
            }
        }
        return ordenDeCompra;
    }

    private OrdenDeCompra obtenerDatosStaff(OrdenDeCompra ordenDeCompra)
    {
        if (ordenDeCompra.getStaffId() != null) {
            try {
                Object staff = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8087/api/v1/empleados/" + ordenDeCompra.getStaffId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                ordenDeCompra.setDatosStaff(staff);
            } catch (Exception e) {
                ordenDeCompra.setDatosStaff("Datos de staff no disponibles");
            }
        }
        return ordenDeCompra;
    }
}   
