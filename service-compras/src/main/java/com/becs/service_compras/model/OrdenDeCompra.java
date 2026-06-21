package com.becs.service_compras.model;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdenDeCompra 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental", example = "1")
    private Long id;

    @NotNull(message = "Debe tener el ID del proveedor")
    @Schema(description = "ID para asociar al proveedor a la compra", example = "1")
    private Long proveedorId;

    @NotNull(message = "Debe tener el ID del staff")
    @Schema(description = "ID para asociar al Staff a la compra")
    private Long staffId;

    @NotNull(message = "Debe tener la fecha de la compra")
    @Schema(description = "Fecha en la que se realizo la compra")
    private LocalDate fecha;

    @NotNull(message = "Debe ingresar el estado de la compra")
    @Schema(description = "Estado en el que se encuentra la compra realizada", example = "Procesando")
    private boolean estado;

    @Schema(description = "Datos detallados del proveedor cargados via webClient", accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosProveedor;

    @Schema(description = "Datos detallados del staff cargados via webClient", accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosStaff;
}
