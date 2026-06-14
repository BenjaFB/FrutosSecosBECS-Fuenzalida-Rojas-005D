package com.becs.service_compras.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Compras realizadas por el local")
public class OrdenDeCompra 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único autoincremental de la orden de compra", example = "1")
    private Long id;

    @NotNull(message = "Debe indicar el ID del proveedor")
    @Schema(description = "ID del proveedor (asociado externamente)", example = "2")
    private Long idProveedor;

    @NotNull(message = "Debe indicar el ID del staff que genera la compra")
    @Schema(description = "ID del miembro del staff/personal que generó la orden", example = "5")
    private Long idStaff;

    @NotNull(message = "La fecha de la orden no puede estar vacía")
    @Schema(description = "Fecha en la que se emite la orden de compra", example = "2026-06-14")
    private LocalDate fecha;

    @NotNull(message = "El estado de la orden no puede estar vacío")
    @Schema(description = "Estado actual de la orden (PENDIENTE, RECIBIDO, ANULADO)", example = "PENDIENTE")
    private Boolean estado;

    @Transient
    @Schema(description = "Datos detallados del proveedor, cargados dinámicamente vía WebClient", accessMode = Schema.AccessMode.READ_ONLY)
    private Object datosProveedor;

    @Transient
    @Schema(description = "Datos detallados del empleado/staff, cargados vía WebClient", accessMode = Schema.AccessMode.READ_ONLY)
    private Object datosStaff;
}
