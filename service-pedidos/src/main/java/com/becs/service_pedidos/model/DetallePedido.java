package com.becs.service_pedidos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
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
public class DetallePedido 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @NotNull(message = "Tiene que tener el ID del producto")
    @Schema(description = "Id para asociar al producto con los detalles del pedido" , example = "1")
    private Long productoId;

    @NotNull(message = "La cantidad no puede estar vacia")
    @PositiveOrZero(message = "No puede ser negativa")
    @Schema(description = "Cantidad de productos a comprar" , example = "2")
    private Long cantidad;

    @NotNull(message = "El precio unitario no puede estar vacio")
    @Positive(message = "No puede ser 0")
    @Schema(description = "El precio por unidad del prodcuto" , example = "1500")
    private Long precioUnitario;
    
    @NotNull(message = "El Subtotal no puede estar vacio")
    @Positive(message = "No puede ser 0")
    @Schema(description = "El total de la cantidad * precio unitario" , example = "3000")
    private Long subtotal;

    @OneToOne(mappedBy = "detallePedido")
    @JsonIgnore
    private Pedido pedido;

    @Schema(description = "Datos detallados del producto, se cargan via webClient" , accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosProducto;
}
