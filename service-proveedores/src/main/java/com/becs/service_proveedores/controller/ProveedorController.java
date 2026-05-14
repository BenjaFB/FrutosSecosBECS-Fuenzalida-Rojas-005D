package com.becs.service_proveedores.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_proveedores.model.Proveedor;
import com.becs.service_proveedores.service.ProveedorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/proveedores")
public class ProveedorController 
{
    @Autowired
    ProveedorService proveedorService;

    @GetMapping
    public List<Proveedor> listarProveedores()
    {
        return proveedorService.listarTodosProveedores();
    }

    @GetMapping("{id}")
    public ResponseEntity<Proveedor> buscarProveedorPorId(@Valid @PathVariable Long id)
    {
        return proveedorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Proveedor> crearProveedor(@Valid @RequestBody Proveedor proveedor)
    {
        return ResponseEntity.ok(proveedorService.guardarProveedor(proveedor));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> eliminarProveedor(@Valid @PathVariable Long id)
    {
        proveedorService.eliminarProveedor(id);
        return ResponseEntity.noContent().build();
    }
}
