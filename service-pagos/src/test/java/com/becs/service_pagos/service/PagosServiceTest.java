package com.becs.service_pagos.service;

import com.becs.service_pagos.model.*;
import com.becs.service_pagos.repository.MetodoPagoRepository;
import com.becs.service_pagos.repository.PagosRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PagosServiceTest {

    @Mock
    private PagosRepository pagosRepository;

    @Mock
    private MetodoPagoRepository metodoPagoRepository;

    @Mock
    private WebClient.Builder webClientBuilder;

    @InjectMocks
    private PagosService pagosService;

    @Test
    @DisplayName("Debería guardar un pago correctamente (Verificando Método de Pago y Pedido)")
    void guardarPagoTest() {

        MetodoPago metodo = new MetodoPago();
        metodo.setNombre("Tarjeta de Crédito");

        Pagos pago = new Pagos();
        pago.setIdPedido(100L);
        pago.setMonto(50000);
        pago.setMetodo(metodo);

        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);

        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(new PedidoDTO(100L, "Juan Perez", 50000.0)));

        when(metodoPagoRepository.findByNombreIgnoreCase("Tarjeta de Crédito")).thenReturn(Optional.empty());
        when(metodoPagoRepository.save(any(MetodoPago.class))).thenAnswer(i -> {
            MetodoPago mp = i.getArgument(0);
            mp.setId(1L);
            return mp;
        });
        
        when(pagosRepository.save(any(Pagos.class))).thenAnswer(i -> {
            Pagos p = i.getArgument(0);
            p.setId(50L);
            return p;
        });

        Pagos resultado = pagosService.guardarPago(pago);

        assertNotNull(resultado);
        assertEquals(50L, resultado.getId());
        assertEquals(1L, resultado.getMetodo().getId());
        assertNotNull(resultado.getDatosPedido());
        
        verify(metodoPagoRepository).save(any(MetodoPago.class));
        verify(pagosRepository).save(any(Pagos.class));
    }

    @Test
    @DisplayName("Debería listar todos los pagos con sus datos de pedido")
    void listarTodosLosPagosTest() {

        Pagos pago = new Pagos();
        pago.setIdPedido(200L);
        when(pagosRepository.findAll()).thenReturn(Arrays.asList(pago));

        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);
        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(new Object()));

        List<Pagos> lista = pagosService.listarTodosLosPagos();

        assertFalse(lista.isEmpty());
        assertNotNull(lista.get(0).getDatosPedido());
        verify(pagosRepository).findAll();
    }

    @Test
    @DisplayName("Debería buscar un pago por ID")
    void buscarPagoPorIdTest() {

        Long idPago = 1L;
        Pagos pago = new Pagos();
        pago.setId(idPago);
        pago.setIdPedido(300L);

        when(pagosRepository.findById(idPago)).thenReturn(Optional.of(pago));

        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);
        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(new Object()));

        Optional<Pagos> resultado = pagosService.buscarPagoPorId(idPago);

        assertTrue(resultado.isPresent());
        assertEquals(idPago, resultado.get().getId());
        verify(pagosRepository).findById(idPago);
    }

    @Test
    @DisplayName("Debería eliminar un pago")
    void eliminarPagoTest() {

        Long id = 1L;
        doNothing().when(pagosRepository).deleteById(id);

        pagosService.eliminarPago(id);

        verify(pagosRepository, times(1)).deleteById(id);
    }
}