package com.becs.service_catalogo.model;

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
@AllArgsConstructor
@NoArgsConstructor
public class UnidadMedida 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;
    @NotBlank(message = "La unidad necesita un nombre")
    @Schema(description = "Nombre de la medida" , example = "Gramo")
    private String nombre;
    @NotBlank(message = "La unidad necesita una abreviatura")
    @Schema(description = "Abreviacion del nombre" , example = "gr")
    private String abreviatura;
}
