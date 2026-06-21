package com.becs.service_inventario.service;

import com.becs.service_inventario.model.ProductoDTO;
import com.becs.service_inventario.model.StockProducto;
import com.becs.service_inventario.repository.StockProductoRepository;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StockProductoServiceTest {

    @Mock
    private StockProductoRepository stockProductoRepository;

    @Mock
    private WebClient.Builder webClientBuilder;

    @InjectMocks
    private StockProductoService stockProductoService;

    @Test
    @DisplayName("Debería guardar un stock correctamente consumiendo el microservicio de productos")
    void guardarTest() {

        StockProducto stock = new StockProducto();
        stock.setProductoId(10L);
        stock.setStockMinimo(5L);
        stock.setStockMaximo(20L);

        ProductoDTO productoMock = new ProductoDTO(10L, "Almendra");

        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);

        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(productoMock));

        when(stockProductoRepository.save(any(StockProducto.class))).thenAnswer(i -> {
            StockProducto s = i.getArgument(0);
            s.setId(1L);
            return s;
        });

        StockProducto resultado = stockProductoService.guardar(stock);

        assertNotNull(resultado.getId());
        assertNotNull(resultado.getDatosProducto());
        verify(stockProductoRepository, times(1)).save(stock);
    }

    @Test
    @DisplayName("Debería listar todos los stocks con su información de producto")
    void listarTodosTest() {

        StockProducto s1 = new StockProducto(); s1.setProductoId(1L);
        when(stockProductoRepository.findAll()).thenReturn(Arrays.asList(s1));
        
        WebClient webClient = Mockito.mock(WebClient.class);
        WebClient.RequestHeadersUriSpec uriSpec = Mockito.mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec headersSpec = Mockito.mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = Mockito.mock(WebClient.ResponseSpec.class);
        when(webClientBuilder.build()).thenReturn(webClient);
        when(webClient.get()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(headersSpec);
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Object.class)).thenReturn(Mono.just(new ProductoDTO()));

        List<StockProducto> lista = stockProductoService.listarTodos();

        assertEquals(1, lista.size());
        verify(stockProductoRepository).findAll();
    }

    @Test
    @DisplayName("Debería buscar un stock por ID")
    void buscarPorIdTest() {

        Long id = 1L;
        StockProducto stock = new StockProducto();
        stock.setId(id);
        when(stockProductoRepository.findById(id)).thenReturn(Optional.of(stock));

        StockProducto resultado = stockProductoService.buscarPorId(id);

        assertNotNull(resultado);
        assertEquals(id, resultado.getId());
    }

    @Test
    @DisplayName("Debería eliminar un stock")
    void eliminarTest() {

        Long id = 1L;
        doNothing().when(stockProductoRepository).deleteById(id);

        stockProductoService.eliminar(id);

        verify(stockProductoRepository, times(1)).deleteById(id);
    }
}