package com.becs.service_clientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_clientes.model.Direccion;
import com.becs.service_clientes.service.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/clientes/direcciones")
@Tag(name = "Direcciones", description = "Operaciones relacionadas a las direcciones")
@CrossOrigin(origins = "*") 
public class DireccionController 
{
    @Autowired
    private ClienteService clienteService;

    @Operation(summary = "Obtener todos las direcciones", description = "Retorna una lista con todss las direcciones")
    @GetMapping
    public List<Direccion> listar()
    {
        return clienteService.listarTodasDirecciones();
    }

    @Operation(summary = "Obtener la direccion por el id", description = "Va a retornar una direccion especifica")
    @GetMapping("/{id}")
    public ResponseEntity<Direccion>  buscarPorId(@Valid @PathVariable Long id)
    {
        return clienteService.buscarDireccionporId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Publicar una nueva direccion", description = "Guarda una nueva direccion en la base de datos")
    @PostMapping
    public ResponseEntity<Direccion> crear(@Valid @RequestBody  Direccion direccion)
    {
        return ResponseEntity.ok(clienteService.guardarDireccion(direccion));
    }

    @Operation(summary = "Actualizar la direccion por el id", description = "Va a retornar una direccion especifica actualizada")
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
