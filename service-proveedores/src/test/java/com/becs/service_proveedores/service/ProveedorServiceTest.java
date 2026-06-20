package com.becs.service_proveedores.service;

import com.becs.service_proveedores.model.Contacto;
import com.becs.service_proveedores.model.Proveedor;
import com.becs.service_proveedores.repository.ContactoRepository;
import com.becs.service_proveedores.repository.ProveedorRepository;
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
class ProveedorServiceTest {

    @Mock
    private ProveedorRepository proveedorRepository;

    @Mock
    private ContactoRepository contactoRepository;

    @InjectMocks
    private ProveedorService proveedorService;

    @Test
    @DisplayName("Debería listar todos los proveedores")
    void listarTodosProveedoresTest() {

        Proveedor p1 = new Proveedor();
        p1.setNombreEmpresa("Proveedor A");
        when(proveedorRepository.findAll()).thenReturn(Arrays.asList(p1, new Proveedor()));

        List<Proveedor> resultado = proveedorService.listarTodosProveedores();

        assertEquals(2, resultado.size());
        verify(proveedorRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería buscar un proveedor por ID")
    void buscarPorIdTest() {

        Proveedor proveedor = new Proveedor();
        proveedor.setId(1L);
        when(proveedorRepository.findById(1L)).thenReturn(Optional.of(proveedor));

        Optional<Proveedor> resultado = proveedorService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());
    }

    @Test
    @DisplayName("Debería guardar un proveedor con su contacto correctamente")
    void guardarProveedorTest() {

        Contacto contacto = new Contacto();
        contacto.setMail("test@empresa.com");

        Proveedor proveedor = new Proveedor();
        proveedor.setNombreEmpresa("BECS");
        proveedor.setContacto(contacto);

        when(proveedorRepository.save(any(Proveedor.class))).thenAnswer(invocation -> {
            Proveedor p = invocation.getArgument(0);
            p.setId(1L);
            return p;
        });

        Proveedor resultado = proveedorService.guardarProveedor(proveedor);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals(resultado, resultado.getContacto().getProveedor()); 
        verify(proveedorRepository, times(1)).save(any(Proveedor.class));
    }

    @Test
    @DisplayName("Debería actualizar los datos de un proveedor existente")
    void actualizarProveedorTest() {

        Long id = 1L;
        Proveedor existente = new Proveedor();
        existente.setId(id);
        existente.setNombreEmpresa("Vieja Empresa");
        existente.setContacto(new Contacto());

        Proveedor actualizado = new Proveedor();
        actualizado.setNombreEmpresa("Nueva Empresa");
        actualizado.setContacto(new Contacto());
        actualizado.getContacto().setMail("nuevo@mail.com");

        when(proveedorRepository.findById(id)).thenReturn(Optional.of(existente));
        when(proveedorRepository.save(any(Proveedor.class))).thenAnswer(i -> i.getArgument(0));

        Proveedor resultado = proveedorService.actualizarProveedor(id, actualizado);

        assertEquals("Nueva Empresa", resultado.getNombreEmpresa());
        assertEquals("nuevo@mail.com", resultado.getContacto().getMail());
        verify(proveedorRepository).save(existente);
    }

    @Test
    @DisplayName("Debería eliminar un proveedor por ID")
    void eliminarProveedorTest() {

        Long id = 1L;
        doNothing().when(proveedorRepository).deleteById(id);

        proveedorService.eliminarProveedor(id);

        verify(proveedorRepository, times(1)).deleteById(id);
    }
}