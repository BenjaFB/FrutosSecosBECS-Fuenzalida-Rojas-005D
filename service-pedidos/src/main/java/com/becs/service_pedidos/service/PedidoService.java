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
        if(pedido.getClienteId() != null)
        {
            Object datosCliente = webClientBuilder.build()
                .get()
                .uri("http://localhost:8081/api/v1/clientes/" + pedido.getClienteId())
                .retrieve()
                .bodyToMono(Object.class)
                .block();
            
            if(datosCliente == null)
            {
                throw new RuntimeException("Cliente no encontrado");
            }
            pedido.setDatosCliente(datosCliente);
        }
        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listarPedidos()
    {
        return pedidoRepository.findAll()
                .stream()
                .map(this::obtenerDatosCliente)
                .toList();
    }

    public Optional<Pedido> buscarPedidoPorId(Long id)
    {
        return pedidoRepository.findById(id)
                .map(this::obtenerDatosCliente);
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


}
