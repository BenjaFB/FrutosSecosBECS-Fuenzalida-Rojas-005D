package com.becs.service_promociones.model;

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
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoPromocion 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @NotNull(message = "Tiene que tener el ID del producto")
    @Schema(description = "Id para asociar al producto con los detalles del pedido" , example = "1")
    private Long productoId;

    @NotNull(message = "La cantidad minima no puede estar vacia")
    @Positive(message = "La cantidad minima no puede ser menor o igual a 0")
    @Schema(description = "Es la cantidad minima del producto para que la promocion sea valida", example = "1")
    private Long cantidadMinima;

    @Valid
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "promocion_id")
    private Promocion promocion;

    @Schema(description = "Datos detallados del producto, se cargan via webClient" , accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosProducto;
}
