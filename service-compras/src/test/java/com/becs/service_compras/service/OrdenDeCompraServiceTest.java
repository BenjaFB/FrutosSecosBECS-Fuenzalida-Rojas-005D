package com.becs.service_compras.service;

import com.becs.service_compras.model.*;
import com.becs.service_compras.repository.DetalleCompraRepository;
import com.becs.service_compras.repository.OrdenDeCompraRepository;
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
class OrdenDeCompraServiceTest{

    @Mock
    private DetalleCompraRepository detalleCompraRepository;
    @Mock
    private OrdenDeCompraRepository ordenDeCompraRepository;
    @Mock
    private WebClient.Builder webClientBuilder;

    @InjectMocks
    private OrdenDeCompraService service;

    @Test
    @DisplayName("Debería guardar un detalle y persistir su orden asociada en la BD")
    void guardarDetalleCompletoTest() {

        OrdenDeCompra orden = new OrdenDeCompra();
        orden.setProveedorId(1L);
        orden.setStaffId(1L);

        DetalleCompra detalle = new DetalleCompra();
        detalle.setProductoId(10L);
        detalle.setOrdenDeCompra(orden);

        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);

        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(new Object()));

        when(ordenDeCompraRepository.save(any(OrdenDeCompra.class))).thenAnswer(i -> {
            OrdenDeCompra o = i.getArgument(0);
            o.setId(100L); 
            return o;
        });
        when(detalleCompraRepository.save(any(DetalleCompra.class))).thenAnswer(i -> {
            DetalleCompra d = i.getArgument(0);
            d.setId(500L); 
            return d;
        });

        DetalleCompra resultado = service.guardarDetalle(detalle);

        assertNotNull(resultado);
        assertEquals(500L, resultado.getId());
        assertEquals(100L, resultado.getOrdenDeCompra().getId());
        verify(ordenDeCompraRepository, times(1)).save(any(OrdenDeCompra.class));
        verify(detalleCompraRepository, times(1)).save(any(DetalleCompra.class));
    }

    @Test
    @DisplayName("Debería listar todos los detalles enriquecidos con datos externos")
    void listarDetallesTest() {

        DetalleCompra d1 = new DetalleCompra();
        d1.setProductoId(1L);
        d1.setOrdenDeCompra(new OrdenDeCompra());
        d1.getOrdenDeCompra().setProveedorId(1L);

        when(detalleCompraRepository.findAll()).thenReturn(Arrays.asList(d1));

        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);
        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(new ProductoDTO(1L, "Producto Test")));

        List<DetalleCompra> lista = service.listarDetalles();

        // --- 3. VERIFICACIÓN ---
        assertFalse(lista.isEmpty());
        assertNotNull(lista.get(0).getDatosProducto());
        verify(detalleCompraRepository).findAll();
    }

    @Test
    @DisplayName("Debería buscar un detalle por ID con sus datos completos")
    void buscarDetallePorIdTest() {

        Long id = 1L;
        DetalleCompra detalle = new DetalleCompra();
        detalle.setId(id);
        detalle.setProductoId(10L);

        when(detalleCompraRepository.findById(id)).thenReturn(Optional.of(detalle));

        // Mockeo WebClient
        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);
        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(new Object()));

        Optional<DetalleCompra> resultado = service.buscarDetallePorId(id);

        assertTrue(resultado.isPresent());
        assertEquals(id, resultado.get().getId());
        verify(detalleCompraRepository).findById(id);
    }

    @Test
    @DisplayName("Debería actualizar un detalle y los datos de su orden")
    void actualizarDetalleTest() {

        Long id = 1L;
        DetalleCompra existente = new DetalleCompra();
        existente.setId(id);
        existente.setOrdenDeCompra(new OrdenDeCompra());

        DetalleCompra actualizado = new DetalleCompra();
        actualizado.setProductoId(20L);
        actualizado.setCantidad(10L);
        actualizado.setOrdenDeCompra(new OrdenDeCompra());
        actualizado.getOrdenDeCompra().setProveedorId(5L);

        when(detalleCompraRepository.findById(id)).thenReturn(Optional.of(existente));
        when(detalleCompraRepository.save(any(DetalleCompra.class))).thenAnswer(i -> i.getArgument(0));

        DetalleCompra resultado = service.actualizarDetalle(id, actualizado);

        assertEquals(20L, resultado.getProductoId());
        assertEquals(10, resultado.getCantidad());
        assertEquals(5L, resultado.getOrdenDeCompra().getProveedorId());
        verify(detalleCompraRepository).save(existente);
    }

    @Test
    @DisplayName("Debería eliminar un detalle por ID")
    void eliminarDetalleTest() {

        Long id = 1L;
        doNothing().when(detalleCompraRepository).deleteById(id);

        service.eliminarDetalle(id);

        verify(detalleCompraRepository, times(1)).deleteById(id);
    }
}