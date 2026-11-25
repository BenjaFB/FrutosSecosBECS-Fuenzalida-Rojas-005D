package com.becs.service_promociones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_promociones.model.Promocion;
import com.becs.service_promociones.service.PromocionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/promociones")
@Tag(name = "promociones", description = "Operacion relacionadas con las promociones")
@CrossOrigin(origins = "*")
public class PromocionController 
{
    @Autowired
    PromocionService promocionService;

    @Operation(summary = "Va a mostrar todas las promociones", description = "Retrona una lista con todas las promociones")
    @GetMapping
    public List<Promocion> listarPromociones()
    {
        return promocionService.listarPromociones();
    }

    @Operation(summary = "Obtener una Promocion con el Id", description = "Va a mostrar una promocion especifica de la base de datos")
    @GetMapping("/{id}")
    public ResponseEntity<Promocion> buscarPorId(@PathVariable Long id)
    {
        return promocionService.buscarPromocionPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina una promocion con el Id", description = "Va a eliminar la Promocion seleccionada de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPromocion(@PathVariable Long id)
    {
        promocionService.eliminarPromocion(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publica una nueva Promocion", description = "Guarda una nueva Promocion en la base de datos")
    @PostMapping
    public ResponseEntity<Promocion> guardarPromocion(@Valid @RequestBody Promocion promocion)
    {
        return ResponseEntity.ok(promocionService.guardarPromocion(promocion));
    }

    @Operation(summary = "Actualizar la Promocion por el id", description = "Va a retornar una Promocion especifica actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<Promocion> actualizar(@PathVariable Long id, @RequestBody Promocion promocion)
    {
        Promocion existente = promocionService.buscarPromocionPorId(id).orElse(null);
        if(existente == null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        promocion.setId(id);
        return new ResponseEntity<>(promocionService.guardarPromocion(promocion),HttpStatus.OK);
    }
}
