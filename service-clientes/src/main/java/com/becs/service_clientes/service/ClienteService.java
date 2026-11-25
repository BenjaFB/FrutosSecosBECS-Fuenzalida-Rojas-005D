package com.becs.service_clientes.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.becs.service_clientes.model.Cliente;
import com.becs.service_clientes.model.Direccion;
import com.becs.service_clientes.repository.ClienteRepository;
import com.becs.service_clientes.repository.DireccionRepository;
import jakarta.transaction.Transactional;


@Service
public class ClienteService 
{
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private DireccionRepository direccionRepository;

    
    public List<Cliente> listarTodosClientes()
    {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarClientePorMail(String mail)
    {
        return clienteRepository.findFirstByMailIgnoreCase(mail == null ? "" : mail.trim());
    }

    public Optional<Cliente> buscarClientePorId(Long id)
    {
        return clienteRepository.findById(id);
    }

    public Optional<Direccion> buscarDireccionporId(Long id)
    {
        return direccionRepository.findById(id);
    }

    public List<Direccion> listarTodasDirecciones()
    {
        return direccionRepository.findAll();
    }

    @Transactional
    public Cliente guardarCliente(Cliente cliente) 
    {
        Direccion direccionFinal;
        if (cliente.getDireccion() == null)
        {
            throw new RuntimeException("El cliente debe tener una direccion");
        }

        if(cliente.getDireccion().getId() != null)
        {
            direccionFinal = direccionRepository.findById(cliente.getDireccion().getId())
            .orElseThrow(() -> new RuntimeException("Direccion no encontrada"));
        }
        else
        {
            Direccion direccionRecibida = cliente.getDireccion();

            direccionFinal = direccionRepository
                    .findByDireccionIgnoreCaseAndComunaIgnoreCaseAndRegionIgnoreCase(
                            direccionRecibida.getDireccion(),
                            direccionRecibida.getComuna(),
                            direccionRecibida.getRegion()
                    )
                    .orElseGet(() -> direccionRepository.save(direccionRecibida));
        }
        cliente.setDireccion(direccionFinal);
        return clienteRepository.save(cliente);
    }

    public void eliminar(Long id)
    {
        clienteRepository.deleteById(id);
    }


    @Transactional
    public Direccion guardarDireccion(Direccion direccion)
    {
        if (direccion == null) 
        {
            throw new RuntimeException("La dirección no puede estar vacía");
        }

    return direccionRepository.save(direccion);
}
}