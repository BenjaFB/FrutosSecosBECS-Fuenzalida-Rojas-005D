package com.becs.service_pedidos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
public class DetallePedido 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Tiene que tener el ID del producto")
    private Long productoId;

    @NotNull(message = "La cantidad no puede estar vacia")
    @PositiveOrZero(message = "No puede ser negativa")
    private Long cantidad;

    @NotNull(message = "El precio unitario no puede estar vacio")
    @Positive(message = "No puede ser 0")
    private Long precioUnitario;
    
    @NotNull(message = "El Subtotal no puede estar vacio")
    @Positive(message = "No puede ser 0")
    private Long subtotal;

    @OneToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @Transient
    private Object datosProducto;
}
