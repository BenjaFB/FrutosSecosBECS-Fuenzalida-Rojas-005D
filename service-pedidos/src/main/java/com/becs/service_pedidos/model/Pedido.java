package com.becs.service_pedidos.model;

import java.time.LocalDate;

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
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @NotNull(message = "Debe tener el ID del cliente")
    @Schema(description = "Id para asociar al cliente con su pedido" , example = "1")
    private Long clienteId; // referencia al Cliente en otra BD

    @NotNull(message = "Debe tener la fecha de pedido ingresada")
    @Schema(description = "Fecha en que se realizo el pedido" , example = "2024/05/16")
    private LocalDate fechaPedido;

    @NotNull(message = "Debe tener la fecha de retiro ingresada")
    @Schema(description = "Fecha para retirar el pedido" , example = "2024/05/18")
    private LocalDate fechaRetiro;

    @NotNull(message = "Debe ingresal si se entrego True/False")
    @Schema(description = "Estado en el que esta el pedido, si se entrego o no" , example = "true")
    private Boolean estado;
    
    @NotBlank(message = "Ingrese el canal del pedido")
    @Schema(description = "Canal por el que se realizo el pedido" , example = "Instagram")
    private String canalPedido;

    @Schema(description = "Detalles que podria tener el pedido o su entrega" , example = "Entregar en conserjeria")
    private String observacion;

    @Valid
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detalle_pedido_id")
    private DetallePedido detallePedido;

    @Schema(description = "Datos detallados del cliente, se cargan via webClient" , accessMode = Schema.AccessMode.READ_ONLY)
    @Transient
    private Object datosCliente;
}
