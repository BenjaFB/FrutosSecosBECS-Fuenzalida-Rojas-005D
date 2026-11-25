package com.becs.service_pagos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.becs.service_pagos.model.MetodoPago;
import com.becs.service_pagos.model.Pagos;
import com.becs.service_pagos.repository.MetodoPagoRepository;
import com.becs.service_pagos.repository.PagosRepository;

import jakarta.transaction.Transactional;

@Service
public class PagosService 
{
    @Autowired
    private PagosRepository pagosRepository;

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    @Autowired
    private WebClient.Builder webClientBuilder;


    public List<Pagos> listarTodosLosPagos()
    {
        return pagosRepository.findAll().stream().map(this::obtenerDatosPedido).toList();
    }


    public Optional<Pagos> buscarPagoPorId(Long id)
    {
        return pagosRepository.findById(id).map(this::obtenerDatosPedido);
    }

    public Optional<MetodoPago> buscarMetodoPagoPorId(Long id)
    {
        return metodoPagoRepository.findById(id);
    }

    public List<MetodoPago> listarTodosLosMetodos()
    {
        return metodoPagoRepository.findAll();
    }

    private Pagos obtenerDatosPedido(Pagos pago)
    {
        if (pago.getIdPedido() != null) 
        {
            try {
                Object pedido = webClientBuilder.build()
                    .get()
                    .uri("http://localhost:8085/api/v1/pedidos/" + pago.getIdPedido())
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
                pago.setDatosPedido(pedido);
            } catch (Exception e) {
                pago.setDatosPedido("Información del cliente no disponible");
            }
        }
        return pago;
    }

    public void eliminarPago(Long id)
    {
        pagosRepository.deleteById(id);
    }

    public void eliminarMetodo(Long id)
    {
        metodoPagoRepository.deleteById(id);
    }

    @Transactional
    public Pagos guardarPago(Pagos pago)
    {
        MetodoPago metodoPagoFinal;
        if (pago.getMetodo() == null)
        {
            throw new RuntimeException("El pago debe tener un metodo asociado");
        }
        if(pago.getMetodo().getId() != null)
        {
            metodoPagoFinal = metodoPagoRepository.findById(pago.getMetodo().getId()).orElseThrow(() -> new RuntimeException("Metodo no encontrado"));
        }
        else
        {
            MetodoPago metodoRecibido = pago.getMetodo();

            metodoPagoFinal = metodoPagoRepository
                .findByNombreIgnoreCase(metodoRecibido.getNombre())
                .orElseGet(() -> metodoPagoRepository.save(metodoRecibido));
        }
        pago.setMetodo(metodoPagoFinal);
        if (pago.getIdPedido()!= null)
        {
            Object datosPedido = webClientBuilder.build()
            .get()
            .uri("http://localhost:8085/api/v1/pedidos/" + pago.getIdPedido())
            .retrieve()
            .bodyToMono(Object.class)
            .block();
            if(datosPedido == null)
            {
                throw new RuntimeException("Pedido no encontrado");
            }
            pago.setDatosPedido(datosPedido);
        }
        return pagosRepository.save(pago);
    }

    @Transactional
    public MetodoPago guardarMetodo(MetodoPago metodoPago)
    {
        if(metodoPagoRepository.existsByNombreIgnoreCase(metodoPago.getNombre()))
        {
            throw new RuntimeException("Este metodo de pago ya existe");
        }
        if(metodoPago.getNombre() == null)
        {
            throw new RuntimeException("El metodo tiene que tener un nombre");
        }
        return metodoPagoRepository.save(metodoPago);
    }

   /*  @Transactional
    public Pagos actualizarPago(Long id, Pagos pagoActualizado)
    {
        //Revisar Pago
        Pagos existente = pagosRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Pago no encontrado"));

        if(pagoActualizado.getMetodo()== null)
            throw new RuntimeException("El pago debe tener un metodo de pago");
        existente.setIdPedido(pagoActualizado.getIdPedido());
        existente.setMonto(pagoActualizado.getMonto());
        
        if(pagoActualizado.getMetodo()== null)
            throw new RuntimeException("El pago tiene que tener un metodo de pago");

        MetodoPago metodoPago = pagoActualizado.getMetodo();

        MetodoPago metodoPagoExistente;
        
        if(existente.getMetodo()!= null)
        {
            metodoPagoExistente = existente.getMetodo();
        }
        else
        {
            metodoPagoExistente = new MetodoPago();
        }
        metodoPagoExistente.setDescripcion(metodoPago.getDescripcion());
        metodoPagoExistente.setNombre(metodoPago.getNombre());
        existente.setMetodo(metodoPagoExistente);
        return pagosRepository.save(existente);
    }*/
}
