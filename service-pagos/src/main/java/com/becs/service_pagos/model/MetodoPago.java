package com.becs.service_pagos.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetodoPago 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID Unico Autoincremental", example = "1")
    private Long id;

    @NotBlank(message = "El nombre del metodo de pago no puede estar en blanco")
    @Schema(description = "Nombre del metodo de pago utilizado", example = "Debito")
    private String nombre;

    @NotBlank(message = "Descripcion del metodo de pago no puede estar vacia")
    @Schema(description = "Descripcion del metodo de pago utilizado")
    private String descripcion;

    
}
