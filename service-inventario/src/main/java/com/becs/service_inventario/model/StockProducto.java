package com.becs.service_inventario.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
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
    private Long id;
    
    @NotNull(message = "Tiene que colocar el ID del producto")
    private Long productoId;

    @NotNull(message = "La cantidad no puede ser nula")
    @PositiveOrZero(message = "La cantidad no puede ser negativa")
    private Long cantidad;

    @NotNull(message = "Tiene que tener stock minimo")
    @PositiveOrZero(message = "El stock minimo no puede ser negativo")
    private Long stockMinimo;

    @NotNull(message = "Tiene que tener stock maximo")
    @Positive(message = "El stock maximo tiene que ser mayor a 0")
    private Long stockMaximo;

    @Transient
    private Object datosProducto;
}
