package com.becs.service_clientes.service;

import com.becs.service_clientes.model.Cliente;
import com.becs.service_clientes.model.Direccion;
import com.becs.service_clientes.repository.ClienteRepository;
import com.becs.service_clientes.repository.DireccionRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private DireccionRepository direccionRepository;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    @DisplayName("Debería listar todos los clientes")
    void listarTodosClientesTest() {

        when(clienteRepository.findAll()).thenReturn(Arrays.asList(new Cliente(), new Cliente()));

        List<Cliente> resultado = clienteService.listarTodosClientes();

        assertEquals(2, resultado.size());
        verify(clienteRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería buscar un cliente por ID")
    void buscarClientePorIdTest() {

        Cliente cliente = new Cliente();
        cliente.setId(1L);
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Optional<Cliente> resultado = clienteService.buscarClientePorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());
    }

    @Test
    @DisplayName("Debería guardar un cliente correctamente")
    void guardarClienteTest() {

        Direccion direccion = new Direccion();
        direccion.setDireccion("Calle 123");
        direccion.setComuna("Santiago");
        direccion.setRegion("RM");

        Cliente cliente = new Cliente();
        cliente.setNombre("Carlos");
        cliente.setDireccion(direccion);

        when(direccionRepository.findByDireccionIgnoreCaseAndComunaIgnoreCaseAndRegionIgnoreCase(any(), any(), any()))
                .thenReturn(Optional.empty());
        when(direccionRepository.save(any(Direccion.class))).thenReturn(direccion);
        
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> {
            Cliente c = invocation.getArgument(0);
            c.setId(1L);
            return c;
        });

        Cliente resultado = clienteService.guardarCliente(cliente);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Carlos", resultado.getNombre());
        verify(clienteRepository, times(1)).save(cliente);
    }

    @Test
    @DisplayName("Debería eliminar un cliente")
    void eliminarTest() {

        Long id = 1L;
        doNothing().when(clienteRepository).deleteById(id);

        clienteService.eliminar(id);

        verify(clienteRepository, times(1)).deleteById(id);
    }
}