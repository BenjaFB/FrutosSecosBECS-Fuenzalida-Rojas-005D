package com.becs.service_promociones.model;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Promocion 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Schema(description = "Nombre completo de la promocion", example = "2 x 1 el kilo de mani")
    private String nombre;

    @Schema(description = "descripcion de la promocion", example = "LLeve 2 kilos de mani y pague solo 1")
    private String descripcion;

    @NotBlank(message = "El tipo de descuento no puede estar vacio")
    @Schema(description = "El tipo de descuento al que pertenece", example = "Descuento por primera compra")
    private String tipoDescuento;

    @NotNull(message = "El valor del descuento no puede estar vacio")
    @Positive(message = "El valor tiene que ser mayor a 0")
    @Schema(description = "El valor de descuento de la promocion", example = "2990")
    private Long valorDescuento;

    @NotNull(message = "Debe tener la fecha en la que comienza la promocion")
    @Schema(description = "Es la fecha en la empezara a ser valida la promocion", example = "2026/06/21")
    private LocalDate fechaInicio;

    @NotNull(message = "Debe tener la fecha en la que finzaliza la promocion")
    @Schema(description = "Es la fecha en la que dejara de ser valida la promocion", example = "2026/06/30")
    private LocalDate fechaTermino;

    @NotNull(message = "Debe ingresar si sigue activa o no (true/false)")
    @Schema(description = "Se especifica si la promocion sigue estando activa o no", example = "true")
    private Boolean activo;
}
