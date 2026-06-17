package com.becs.service_compras.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetalleCompra 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental", example = "1")
    private Long id;

    @NotNull(message = "Debe tener el ID de producto")
    @Schema(description = "ID para asociar al producto con los detalles de la compra")
    private Long productoId;

    @NotNull(message = "De incluir la cantidad de la compra")
    @Schema(description = "Cantidad que se desea comprar del producto", example = "3")
    private Long cantidad;

    @NotNull(message = "Debe incluir el precio en el detalle")
    @Schema(description = "El precio unitario del producto para detallar la compra", example = "2000")
    private Long precioUnitario;

    @NotNull(message = "Debe incluir el subtotal del la compra")
    @Schema(description = "Precio total de la compra realizada", example = "6000")
    private Long subtotal;
    
    @Valid
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Orden_de_compra_id")
    private OrdenDeCompra ordenDeCompra;

    @Schema(description = "Datos detallados del producto cargados via webClient", accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosProducto;
}
