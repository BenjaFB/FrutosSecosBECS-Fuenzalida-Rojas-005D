package com.becs.service_clientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_clientes.model.Direccion;
import com.becs.service_clientes.service.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes/direcciones")
public class DireccionController 
{
    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Direccion> listar()
    {
        return clienteService.listarTodasDirecciones();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Direccion>  buscarPorId(@Valid @PathVariable Long id)
    {
        return clienteService.buscarDireccionporId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Direccion> crear(@Valid @RequestBody  Direccion direccion)
    {
        return ResponseEntity.ok(clienteService.guardarDireccion(direccion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Direccion> actualizar(@PathVariable Long id, @RequestBody Direccion direccion)
    {
    Direccion existente = clienteService.buscarDireccionporId(id).orElse(null);
    if (existente == null) 
    {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    existente.setDireccion(direccion.getDireccion());
    existente.setComuna(direccion.getComuna());
    existente.setRegion(direccion.getRegion());
    existente.setReferencia(direccion.getReferencia());

    Direccion actualizada = clienteService.guardarDireccion(existente);

    return ResponseEntity.ok(actualizada);
    }
}
