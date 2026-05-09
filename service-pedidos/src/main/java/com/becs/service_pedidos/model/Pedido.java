package com.becs.service_pedidos.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pedido 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId; // referencia al Cliente en otra BD

    private LocalDate fechaPedido;
    private LocalDate fechaRetiro;

    private String estado;
    private String canalPedido;
    private String observacion;

    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL)
    private DetallePedido detalle;

    @Transient
    private Object datosCliente;
}
