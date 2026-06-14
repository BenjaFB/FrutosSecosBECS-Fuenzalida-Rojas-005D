package com.becs.service_compras.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Modelo para representar los detalles de compras del local")
public class DetalleCompra 
{   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del detalle", example = "1")
    private Long id;

    @NotNull(message = "Debe indicar el ID del staff")
    @Schema(description = "ID del miembro del personal (asociado externamente)", example = "5")
    private Long idStaff;

    @NotNull(message = "Debe indicar el ID del producto")
    @Schema(description = "ID del fruto seco a comprar", example = "3")
    private Long idProducto;

    @NotNull(message = "La cantidad no puede estar vacía")
    @Positive(message = "La cantidad debe ser mayor a cero")
    @Schema(description = "Cantidad comprada", example = "50")
    private Long cantidad;

    @NotNull(message = "El precio unitario no puede estar vacío")
    @Positive(message = "El precio debe ser positivo")
    @Schema(description = "Precio unitario cobrado por el proveedor", example = "7500")
    private Long precioUnitario;

    @NotNull(message = "El subtotal no puede estar vacío")
    @Schema(description = "Subtotal de la línea (cantidad * precio)", example = "375000")
    private Long subtotal;

    @NotNull(message = "El detalle debe estar acoplado a una Orden de Compra")
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_orden_compra")
    @JsonIgnore
    private OrdenDeCompra ordenDeCompra;

    @Transient
    @Schema(description = "Datos del staff cargados vía WebClient", accessMode = Schema.AccessMode.READ_ONLY)
    private Object datosStaff;

    @Transient
    @Schema(description = "Datos del producto cargados vía WebClient", accessMode = Schema.AccessMode.READ_ONLY)
    private Object datosProducto;
}
