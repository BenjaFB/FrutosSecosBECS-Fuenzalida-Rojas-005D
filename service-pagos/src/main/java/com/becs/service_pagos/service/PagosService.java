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
        return pagosRepository.findById(id);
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
        if(pago.getIdPedido() != null){
            try {
                Object Pedido = webClientBuilder.build().get().uri(null)
            }
        }
    }
}
