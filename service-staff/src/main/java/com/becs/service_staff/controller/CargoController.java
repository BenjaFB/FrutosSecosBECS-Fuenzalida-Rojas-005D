package com.becs.service_staff.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.becs.service_staff.model.Cargo;
import com.becs.service_staff.model.Empleado;
import com.becs.service_staff.service.EmpleadoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/empleados/cargos")
@Tag(name = "Cargos", description = "Operaciones relacionadas a los cargos posibles del negocio")
@CrossOrigin(origins = "*")
public class CargoController {
    @Autowired
    private  EmpleadoService empleadoService;

    @Operation( summary = "Listar todos los cargos",description = "Obtiene una lista con todos los cargos registrados en el microservicio Staff.")
    @GetMapping
    public List<Cargo> listar() 
    {
        return empleadoService.listarCargos();
    }

    @Operation(summary = "Buscar cargo por ID",description = "Busca un cargo específico utilizando su identificador único. Retorna 404 si el cargo no existe.")
    @GetMapping("/{id}")
    public ResponseEntity<Cargo> buscarPorId(@PathVariable Long id) 
    {
        return empleadoService.buscarCargoPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear un nuevo cargo",description = "Registra un nuevo cargo. El nombre no puede repetirse con otro cargo existente.")
    @PostMapping
    public ResponseEntity<Cargo> guardar(@Valid @RequestBody Cargo cargo) 
    {
        Cargo cargoGuardado = empleadoService.guardarCargo(cargo);
        return new ResponseEntity<>(cargoGuardado,HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar un cargo", description = "Actualiza los atributos de un cargo en especifico")
    @PutMapping("/{id}")
    public ResponseEntity<Cargo> actualizar(@PathVariable Long id,@Valid @RequestBody Cargo cargo) 
    {
        Cargo existente = empleadoService.buscarCargoPorId(id).orElse(null);
        if (existente == null) 
        { 
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        cargo.setId(id);
        return new ResponseEntity<>(empleadoService.guardarCargo(cargo), HttpStatus.OK);
    }

    @Operation(summary = "Eliminar un cargo",description = "Elimina un cargo utilizando su ID. Retorna el estado 204 cuando la eliminación se realiza correctamente.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) 
    {
        empleadoService.eliminarCargo(id);
        return ResponseEntity.noContent().build();
    }
}
