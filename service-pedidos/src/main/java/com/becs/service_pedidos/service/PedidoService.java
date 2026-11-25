package com.becs.service_pedidos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.reactive.function.client.WebClient;

import com.becs.service_pedidos.model.DetallePedido;
import com.becs.service_pedidos.model.Pedido;
import com.becs.service_pedidos.repository.DetallePedidoRepository;
import com.becs.service_pedidos.repository.PedidoRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Validated
@Service
public class PedidoService 
{
    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private DetallePedidoRepository detallePedidoRepository;
    @Autowired
    private WebClient.Builder webClientBuilder;

    @Transactional
    public Pedido guardarPedido(@Valid Pedido pedido) 
    {

        if (pedido.getClienteId() != null) {
            Object datosCliente = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8081/api/v1/clientes/" + pedido.getClienteId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
            if (datosCliente == null) {
                throw new RuntimeException("Cliente no encontrado");
            }
            pedido.setDatosCliente(datosCliente);
        }
        // Si el pedido trae detalle, validar producto y asociar ambos lados
        if (pedido.getDetallePedido() != null) {
            DetallePedido detalle = pedido.getDetallePedido();
            if (detalle.getProductoId() != null) {
                Object datosProducto = webClientBuilder.build()
                        .get()
                        .uri("http://localhost:8082/api/v1/productos/" + detalle.getProductoId())
                        .retrieve()
                        .bodyToMono(Object.class)
                        .block();
                if (datosProducto == null) {
                    throw new RuntimeException("Producto no encontrado");
                }
                detalle.setDatosProducto(datosProducto);
            }
            // Esta es la parte equivalente a contacto.setProveedor(proveedor)
            detalle.setPedido(pedido);
        }
        return pedidoRepository.save(pedido);
}
    public List<Pedido> listarPedidos()
    {
    return pedidoRepository.findAll()
            .stream()
            .map(this::obtenerDatosCliente)
            .map(this::obtenerDatosProductoDelPedido)
            .toList();
    }

    public Optional<Pedido> buscarPedidoPorId(Long id)
    {
    return pedidoRepository.findById(id)
            .map(this::obtenerDatosCliente)
            .map(this::obtenerDatosProductoDelPedido);
    }

    public void eliminarPedido(Long id)
    {
        pedidoRepository.deleteById(id);
    }

    private Pedido obtenerDatosCliente(Pedido pedido) {
        if (pedido.getClienteId() != null) {
            try {
                Object cliente = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8081/api/v1/clientes/" + pedido.getClienteId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                pedido.setDatosCliente(cliente);
            } catch (Exception e) {
                pedido.setDatosCliente("Información del cliente no disponible");
            }
        }
        return pedido;
    }

    @Transactional
    public DetallePedido guardarDetalle(@Valid DetallePedido detallePedido) {
        if (detallePedido.getProductoId() != null) {
            Object datosProducto = webClientBuilder.build()
                .get()
                .uri("http://localhost:8082/api/v1/productos/" + detallePedido.getProductoId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
            
            if (datosProducto == null) {
                throw new RuntimeException("Producto no encontrado");
            }
            detallePedido.setDatosProducto(datosProducto);
        }
        //aqui estamos verificando que el pedido asociado exista en nuestra BD
        if (detallePedido.getPedido() != null && detallePedido.getPedido().getId() != null) {
            Pedido pedido = pedidoRepository.findById(detallePedido.getPedido().getId())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
            detallePedido.setPedido(pedido);

            pedido.setDetallePedido(detallePedido);
            detallePedido.setPedido(pedido);
        }
        return detallePedidoRepository.save(detallePedido);
    }

    public List<DetallePedido> listarDetalles()
    {
        return detallePedidoRepository.findAll()
        .stream()
        .map(this::obtenerDatosProducto)
        .toList();
    }

    public Optional<DetallePedido> buscarDetallesPorId(Long id)
    {
        return detallePedidoRepository.findById(id)
                .map(this::obtenerDatosProducto);
    }

    public void eliminarDetalles(Long id)
    {
        detallePedidoRepository.deleteById(id);
    }

    private DetallePedido obtenerDatosProducto(DetallePedido detallePedido)
    {
        if (detallePedido.getProductoId() != null) {
            try {
                Object producto = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8082/api/v1/productos/" + detallePedido.getProductoId())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                detallePedido.setDatosProducto(producto);
            } catch (Exception e) {
                detallePedido.setDatosProducto("Información del producto no disponible");
            }
        }
        return detallePedido;
    }

    private Pedido obtenerDatosProductoDelPedido(Pedido pedido) 
    {
    if (pedido.getDetallePedido() != null) 
    {
        obtenerDatosProducto(pedido.getDetallePedido());
    }
    return pedido;
    }

    //Actualizar
    @Transactional
    public Pedido actualizarPedido(Long id, Pedido pedidoActualizado) 
    {
    //Revisar Pedido
    Pedido existente = pedidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    existente.setClienteId(pedidoActualizado.getClienteId());
    existente.setFechaPedido(pedidoActualizado.getFechaPedido());
    existente.setFechaRetiro(pedidoActualizado.getFechaRetiro());
    existente.setEstado(pedidoActualizado.getEstado());
    existente.setCanalPedido(pedidoActualizado.getCanalPedido());
    existente.setObservacion(pedidoActualizado.getObservacion());
    if (pedidoActualizado.getDetallePedido() == null) 
    {
        throw new RuntimeException("El pedido debe tener un detalle");
    }

    //Revisar detalle
    DetallePedido detalleRecibido = pedidoActualizado.getDetallePedido();

    DetallePedido detalleExistente;

    if (existente.getDetallePedido() != null) 
    {
        detalleExistente = existente.getDetallePedido();
    } 
    else 
    {
        detalleExistente = new DetallePedido();
    }
    detalleExistente.setProductoId(detalleRecibido.getProductoId());
    detalleExistente.setCantidad(detalleRecibido.getCantidad());
    detalleExistente.setPrecioUnitario(detalleRecibido.getPrecioUnitario());
    detalleExistente.setSubtotal(detalleRecibido.getSubtotal());
    detalleExistente.setPedido(existente);
    existente.setDetallePedido(detalleExistente);
    return pedidoRepository.save(existente);
    }


}
