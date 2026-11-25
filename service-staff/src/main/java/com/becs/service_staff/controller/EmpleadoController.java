package com.becs.service_staff.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.becs.service_staff.model.Empleado;
import com.becs.service_staff.service.EmpleadoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/empleados")
@Tag(name = "Empleados", description = "Operaciones relacionadas a los empleados y staff general")
@CrossOrigin(origins = "*")
public class EmpleadoController 
{

    @Autowired
    private EmpleadoService empleadoService;

    @Operation(summary = "Obtener todos los staff", description = "Retorna una lista con todos los staff")
    @GetMapping
    public List<Empleado> listar() 
    {
        return empleadoService.listarEmpleados();
    }

    @Operation(summary = "Obtener staff por id", description = "Busca un staff en especifico por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> buscarPorId(@PathVariable Long id) 
    {
        return empleadoService.buscarEmpleadoPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Ingresa un nuevo staff", description = "Ingresa y retorna el staff ingresado")
    @PostMapping
    public ResponseEntity<Empleado> guardar(@Valid @RequestBody Empleado empleado) 
    {
        return new ResponseEntity<>(empleadoService.guardarEmpleado(empleado),HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar un staff", description = "Actualiza los atributos de un staff en especifico")
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id,@Valid @RequestBody Empleado empleado) 
    {
        Empleado existente = empleadoService.buscarEmpleadoPorId(id).orElse(null);
        if (existente == null) 
        { 
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        empleado.setId(id);
        return new ResponseEntity<>(empleadoService.guardarEmpleado(empleado), HttpStatus.OK);
    }

    @Operation(summary = "Eliminar staff", description = "Elimina un staff especificado por el ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) 
    {
        empleadoService.eliminarEmpleado(id);
        return ResponseEntity.noContent().build();
    }
}
