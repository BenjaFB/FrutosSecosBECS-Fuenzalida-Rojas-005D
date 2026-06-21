package com.becs.service_clientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "Operaciones relacionadas a los clientes")
@CrossOrigin(origins = "*") 
public class ClienteController 
{
    @Autowired
    private ClienteService clienteService;

    @Operation(summary = "Obtener todos los clientes", description = "Retorna una lista con todos los clientes")
    @GetMapping
    public List<Cliente> listar()
    {
        return clienteService.listarTodosClientes();
    }

    @Operation(summary = "Obtener al cliente por el id", description = "Va a retornar un cliente especifico")
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarporID(@Valid @PathVariable Long id)
    {
        return clienteService.buscarClientePorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Publicar un nuevo cliente", description = "Guarda un nuevo cliente en la base de datos")
    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente cliente)
    {
        return ResponseEntity.ok(clienteService.guardarCliente(cliente));
    }
    
    @Operation(summary = "Elimina un cliente con el Id", description = "Va a eliminar el cliente seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Valid @PathVariable Long id)
    {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Actualizar el cliente por el id", description = "Va a retornar un cliente especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente cliente) 
    {
        Cliente existente = clienteService.buscarClientePorId(id).orElse(null);
        if (existente == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    cliente.setId(id);
    return new ResponseEntity<>(clienteService.guardarCliente(cliente), HttpStatus.OK);
    }

}
