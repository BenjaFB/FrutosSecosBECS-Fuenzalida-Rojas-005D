package com.becs.service_proveedores.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.becs.service_proveedores.model.Contacto;
import com.becs.service_proveedores.model.Proveedor;
import com.becs.service_proveedores.repository.ContactoRepository;
import com.becs.service_proveedores.repository.ProveedorRepository;
import jakarta.transaction.Transactional;

@Service
public class ProveedorService 
{
    @Autowired
    private ProveedorRepository proveedorRepository;
    
    @Autowired
    private ContactoRepository contactoRepository;

    public List<Proveedor> listarTodosProveedores()
    {
        return proveedorRepository.findAll();
    }

    public List<Contacto> listarTodosContactos()
    {
        return contactoRepository.findAll();
    }

    public Optional<Proveedor> buscarPorId(Long id)
    {
        return proveedorRepository.findById(id);
    }

    @Transactional //Si Existe el contacto del proveedor lo guarda y si no lo crea
    public Proveedor guardarProveedor(Proveedor proveedor)
    {
        if(proveedor.getContacto()== null)
        {
            throw new RuntimeException("El proveedor tiene que tener un contacto");
        }

        proveedor.getContacto().setProveedor(proveedor);
        return proveedorRepository.save(proveedor);
    }

    public void eliminarProveedor(Long id)
    {
        proveedorRepository.deleteById(id);
    }

    public void eliminarContacto(Long id)
    {
        contactoRepository.deleteById(id);
    }

    @Transactional
    public Proveedor actualizarProveedor(Long id, Proveedor proveedorActualizado) 
    {
    Proveedor existente = proveedorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

    existente.setRut(proveedorActualizado.getRut());
    existente.setNombreEmpresa(proveedorActualizado.getNombreEmpresa());
    existente.setRazonSocial(proveedorActualizado.getRazonSocial());
    existente.setDireccion(proveedorActualizado.getDireccion());

    if (proveedorActualizado.getContacto() == null) 
    {
        throw new RuntimeException("El proveedor tiene que tener un contacto");
    }

    Contacto contactoExistente;

    if (existente.getContacto() != null) 
    {
        contactoExistente = existente.getContacto();
    } 
    else 
    {
        contactoExistente = new Contacto();
    }
    contactoExistente.setTelefono(proveedorActualizado.getContacto().getTelefono());
    contactoExistente.setMail(proveedorActualizado.getContacto().getMail());
    contactoExistente.setProveedor(existente);
    existente.setContacto(contactoExistente);
    return proveedorRepository.save(existente);
}
}
