package com.becs.service_catalogo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.becs.service_catalogo.model.Categoria;
import com.becs.service_catalogo.model.Producto;
import com.becs.service_catalogo.model.UnidadMedida;
import com.becs.service_catalogo.repository.CategoriaRepository;
import com.becs.service_catalogo.repository.ProductoRepository;
import com.becs.service_catalogo.repository.UnidadMedidaRepository;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;
    @Mock
    private CategoriaRepository categoriaRepository;
    @Mock
    private UnidadMedidaRepository unidadMedidaRepository;

    @InjectMocks
    private ProductoService productoService;

    @Test
    @DisplayName("Debería listar todos los productos")
    void listarProductosTest() {

        Producto p1 = new Producto();
        p1.setNombre("Producto A");
        when(productoRepository.findAll()).thenReturn(Arrays.asList(p1, new Producto()));

        List<Producto> resultado = productoService.listarProductos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería buscar un producto por ID")
    void buscarPorIdTest() {

        Producto producto = new Producto();
        producto.setId(10L);
        producto.setNombre("Almendra");
        when(productoRepository.findById(10L)).thenReturn(Optional.of(producto));

        Optional<Producto> resultado = productoService.buscarporId(10L);

        assertTrue(resultado.isPresent());
        assertEquals("Almendra", resultado.get().getNombre());
    }

    @Test
    @DisplayName("Debería guardar un producto con categoría y unidad de medida correctamente")
    void guardarProductoTest() {

        Categoria cat = new Categoria(); cat.setId(1L); cat.setNombre("Fruto seco");
        UnidadMedida um = new UnidadMedida(); um.setId(1L); um.setNombre("Kilo");
        
        Producto productoParaGuardar = new Producto();
        productoParaGuardar.setNombre("Almendra");
        productoParaGuardar.setCategoria(cat);
        productoParaGuardar.setUnidadMedida(um);

        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(cat));
        when(unidadMedidaRepository.findById(1L)).thenReturn(Optional.of(um));
        
        when(productoRepository.save(any(Producto.class))).thenAnswer(invocation -> {
            Producto p = invocation.getArgument(0);
            p.setId(1L); 
            return p;
        });

        Producto resultado = productoService.guardar(productoParaGuardar);

        // 3. Verificación
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Almendra", resultado.getNombre());
        assertEquals("Fruto seco", resultado.getCategoria().getNombre());
        verify(productoRepository).save(any(Producto.class));
    }

    @Test
    @DisplayName("Debería eliminar un producto por ID")
    void eliminarProductoTest() {

        Long idEliminar = 1L;
        doNothing().when(productoRepository).deleteById(idEliminar);

        productoService.eliminar(idEliminar);

        verify(productoRepository, times(1)).deleteById(idEliminar);
    }

}