package com.becs.service_pagos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor
public class PedidoDTO 
{
    private Long id;
    private String cliente;
    private Double total;
}