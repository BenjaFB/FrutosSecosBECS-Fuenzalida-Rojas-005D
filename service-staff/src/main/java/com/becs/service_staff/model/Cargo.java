package com.becs.service_staff.model;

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
public class Cargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @NotBlank(message = "El nombre del cargo es obligatorio")
    @Column(nullable = false, unique = true)
    @Schema(description = "Nombre del cargo" , example = "Supervisor")
    private String nombre;

    @Schema(description = "Descripcion del cargo" , example = "Supervisa el estado de los productos")
    private String descripcion;

    @Column(nullable = false)
    @Schema(description = "Verifica si el cargo esta Activo o No" , example = "true")
    private Boolean activo = true;
}
