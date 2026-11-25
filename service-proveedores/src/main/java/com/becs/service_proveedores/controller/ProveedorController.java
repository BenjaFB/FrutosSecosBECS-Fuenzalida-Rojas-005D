package com.becs.service_proveedores.controller;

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

import com.becs.service_proveedores.model.Contacto;
import com.becs.service_proveedores.model.Proveedor;
import com.becs.service_proveedores.service.ProveedorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/proveedores")
@Tag(name = "Proveedores", description = "Operaciones relacionadas a los proveedores y contacto")
@CrossOrigin(origins = "*") 
public class ProveedorController 
{
    @Autowired
    ProveedorService proveedorService;

    @Operation(summary = "Obtener todos los proveedores", description = "Retorna una lista con todos los proveedores")
    @GetMapping
    public List<Proveedor> listarProveedores()
    {
        return proveedorService.listarTodosProveedores();
    }

    @Operation(summary = "Obtener todos los contactos", description = "Retorna una lista con todos los contactos")
    @GetMapping("/contactos")
    public List<Contacto> listarContactos()
    {
        return proveedorService.listarTodosContactos();
    }

    @Operation(summary = "Obtener un proveedor por el id", description = "Va a retornar un proveedor especifico")
    @GetMapping("{id}")
    public ResponseEntity<Proveedor> buscarProveedorPorId(@Valid @PathVariable Long id)
    {
        return proveedorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Publicar un nuevo proveedor", description = "Guarda un nuevo proveedor en la base de datos")
    @PostMapping
    public ResponseEntity<Proveedor> crearProveedor(@Valid @RequestBody Proveedor proveedor)
    {
        return ResponseEntity.ok(proveedorService.guardarProveedor(proveedor));
    }

    @Operation(summary = "Elimina un proveedor con el Id", description = "Va a eliminar el proveedor seleccionado de la base de datos")
    @DeleteMapping("{id}")
    public ResponseEntity<Void> eliminarProveedor(@Valid @PathVariable Long id)
    {
        proveedorService.eliminarProveedor(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Actualizar el proveedor por el id", description = "Va a retornar un proveedor especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<Proveedor> actualizar(@PathVariable Long id, @Valid @RequestBody Proveedor proveedor) 
    {
        Proveedor existente = proveedorService.buscarPorId(id).orElse(null);
    if (existente == null) 
    {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
        proveedor.setId(id);
        return new ResponseEntity<>(proveedorService.actualizarProveedor(id, proveedor), HttpStatus.OK);
    }
}
