package com.becs.service_inventario.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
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

    private Long productoId; //Ya que producto es otra BD, aqui se hace la referencia a catalogo

    private Long cantidad;
    private Long stockMinimo;
    private Long stockMaximo;

    @Transient
    private Object datosProducto; //Le decimos que los ignore o que no cree una tabla de eso
}
