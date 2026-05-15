package com.becs.service_clientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_clientes.model.Cliente;
import com.becs.service_clientes.service.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController 
{
    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> listar()
    {
        return clienteService.listarTodosClientes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarporID(@Valid @PathVariable Long id)
    {
        return clienteService.buscarClientePorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente cliente)
    {
        return ResponseEntity.ok(clienteService.guardarCliente(cliente));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Valid @PathVariable Long id)
    {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente cliente) 
    {
<<<<<<< HEAD
        Cliente existente = clienteService.buscarporId(id).orElse(null);
=======
        Cliente existente = clienteService.buscarClientePorId(id).orElse(null);
>>>>>>> 825359f935bb9652e7a3fb2f257d99ece2c4cb56
        if (existente == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    cliente.setId(id);
<<<<<<< HEAD
    return new ResponseEntity<>(clienteService.guardar(cliente), HttpStatus.OK);
    }

=======
    return new ResponseEntity<>(clienteService.guardarCliente(cliente), HttpStatus.OK);
    }
>>>>>>> 825359f935bb9652e7a3fb2f257d99ece2c4cb56
}
