package com.becs.service_pedidos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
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

    private Long productoId; // referencia al catálogo, en otra BD

    private Long cantidad;
    private Long precioUnitario;
    private Long subtotal;

    @OneToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @Transient
    private Object datosProducto;
}
