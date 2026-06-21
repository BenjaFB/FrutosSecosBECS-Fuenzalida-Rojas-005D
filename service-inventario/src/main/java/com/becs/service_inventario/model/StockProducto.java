package com.becs.service_inventario.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockProducto 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;
    
    @NotNull(message = "Tiene que colocar el ID del producto")
    @Schema(description = "Id que identifica al producto a almacenar" , example = "1")
    private Long productoId;

    @NotNull(message = "La cantidad no puede ser nula")
    @PositiveOrZero(message = "La cantidad no puede ser negativa")
    @Schema(description = "Cantidad almacenada del producto" , example = "400")
    private Long cantidad;

    @NotNull(message = "Tiene que tener stock minimo")
    @PositiveOrZero(message = "El stock minimo no puede ser negativo")
    @Schema(description = "Cantidad minima que debe estar almacenada" , example = "50")
    private Long stockMinimo;

    @NotNull(message = "Tiene que tener stock maximo")
    @Positive(message = "El stock maximo tiene que ser mayor a 0")
    @Schema(description = "Cantidad maxima que se puede almacenar" , example = "800")
    private Long stockMaximo;

    @Schema(description = "Datos detallado del producto, se cargaran via webClient", accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosProducto;
}
