package com.becs.service_pedidos.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @NotNull(message = "Debe tener el ID del cliente")
    private Long clienteId; // referencia al Cliente en otra BD

    @NotNull(message = "Debe tener la fecha de pedido ingresada")
    private LocalDate fechaPedido;

    @NotNull(message = "Debe tener la fecha de retiro ingresada")
    private LocalDate fechaRetiro;

    @NotNull(message = "Debe ingresal si se entrego True/False")
    private Boolean estado;
    
    @NotBlank(message = "Ingrese el canal del pedido")
    private String canalPedido;

    private String observacion;

    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL)
    private DetallePedido detalle;

    @Transient
    private Object datosCliente;
}
