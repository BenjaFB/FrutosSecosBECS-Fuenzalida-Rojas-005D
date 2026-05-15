package com.becs.service_catalogo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.becs.service_catalogo.model.Categoria;
import com.becs.service_catalogo.model.Producto;
import com.becs.service_catalogo.model.UnidadMedida;
import com.becs.service_catalogo.repository.CategoriaRepository;
import com.becs.service_catalogo.repository.ProductoRepository;
import com.becs.service_catalogo.repository.UnidadMedidaRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductoService 
{
    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private UnidadMedidaRepository unidadMedidaRepository;
    
    public List<Producto> listarProductos()
    {
        return productoRepository.findAll();
    }

    public List<Categoria> listarCategorias()
    {
        return categoriaRepository.findAll();
    }

    public List<UnidadMedida> listarMedidas()
    {
        return unidadMedidaRepository.findAll();
    }

    public Optional<Producto> buscarporId(Long id)
    {
        return productoRepository.findById(id);
    }

    @Transactional
public Producto guardar(Producto producto) {

    if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {
        Categoria categoria = categoriaRepository.findById(producto.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        producto.setCategoria(categoria);
    }
    if (producto.getUnidadMedida() != null && producto.getUnidadMedida().getId() != null) {
        UnidadMedida unidadMedida = unidadMedidaRepository.findById(producto.getUnidadMedida().getId())
                .orElseThrow(() -> new RuntimeException("Unidad de medida no encontrada"));
        producto.setUnidadMedida(unidadMedida);
    }
    return productoRepository.save(producto);
}

    public void eliminar(Long id)
    {
        productoRepository.deleteById(id);
    }


}
