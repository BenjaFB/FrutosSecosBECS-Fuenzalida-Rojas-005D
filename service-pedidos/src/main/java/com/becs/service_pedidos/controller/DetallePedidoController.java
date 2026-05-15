package com.becs.service_pedidos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_pedidos.model.DetallePedido;
import com.becs.service_pedidos.service.PedidoService;

@RestController
@RequestMapping("/pedidos/detalles")
public class DetallePedidoController 
{
    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public List<DetallePedido> listarDetalles()
    {
        return pedidoService.listarDetalles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetallePedido> buscarPorId(@PathVariable Long id)
    {
        return pedidoService.buscarDetallesPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalles(@PathVariable Long id)
    {
        pedidoService.eliminarDetalles(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<DetallePedido> guardarDetalles(@RequestBody DetallePedido detallePedido)
    {
        return ResponseEntity.ok(pedidoService.guardarDetalle(detallePedido));
    }

    
}
