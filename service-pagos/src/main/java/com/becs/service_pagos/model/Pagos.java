package com.becs.service_pagos.model;



import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pagos 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID Unico autoincremental" , example = "1")
    private Long id;

    @NotNull(message = "Tiene que colocar el monto de la venta")
    @PositiveOrZero(message = "La cantidad no puede ser negativa")
    @Schema(description = "Monto cancelado al momento de pagar", example = "4500")
    private Integer monto;

    @NotNull(message = "Tiene que colocar el ID del pedido")
    @Schema(description = "ID del pedido relacionada al pago", example = "1")
    private Long idPedido;

    @NotNull(message = "Tiene que colocar el id del pedido")
    @Schema(description = "ID del metodo de pago seleccionado para pagar", example = "1")
    private Long idMetodo;

    @Schema(description = "Datos detallados del pedido cargados via WebClient", accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosPedido;

    @ManyToOne
    @JoinColumn(name = "metodo_id")
    private MetodoPago metodo;

}
