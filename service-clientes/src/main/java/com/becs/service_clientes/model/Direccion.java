package com.becs.service_clientes.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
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
@AllArgsConstructor
@NoArgsConstructor
public class Direccion 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @NotBlank(message = "Tiene que tener una direccion")
    @Column(nullable = false)
    @Schema(description = "Direccion exacta con su numero" , example = "San martin 654")
    private String direccion;

    @NotBlank(message = "Tiene que tener una comuna")
    @Column(nullable = false)
    @Schema(description = "Comuna a la que pertenece la direccion" , example = "Maipu")
    private String comuna;

    @NotBlank(message = "Tiene que tener una region")
    @Column(nullable = false)
    @Schema(description = "Region de la direccion" , example = "Metropolitana")
    private String region;
    
    private String referencia;
}
