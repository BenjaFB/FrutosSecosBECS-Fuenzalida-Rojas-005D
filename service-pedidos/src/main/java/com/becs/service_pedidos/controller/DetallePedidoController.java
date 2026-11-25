package com.becs.service_pedidos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_pedidos.model.DetallePedido;
import com.becs.service_pedidos.service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/pedidos/detalles")
@Tag(name = "Detalles", description = "Operaciones relacionadas a los detalles de los pedidos")
@CrossOrigin(origins = "*") 
public class DetallePedidoController 
{
    @Autowired
    private PedidoService pedidoService;

    @Operation(summary = "Obtener todos los detalles de los pedidos", description = "Retorna una lista con todos las detalles")
    @GetMapping
    public List<DetallePedido> listarDetalles()
    {
        return pedidoService.listarDetalles();
    }

    @Operation(summary = "Obtener un detalle por el id", description = "Va a retornar un detalle especifico")
    @GetMapping("/{id}")
    public ResponseEntity<DetallePedido> buscarPorId(@PathVariable Long id)
    {
        return pedidoService.buscarDetallesPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina un pedido con el Id", description = "Va a eliminar el detalle seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDetalles(@PathVariable Long id)
    {
        pedidoService.eliminarDetalles(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publicar un nuevo detalle", description = "Guarda un nuevo detalle en la base de datos")
    @PostMapping
    public ResponseEntity<DetallePedido> guardarDetalles(@RequestBody DetallePedido detallePedido)
    {
        return ResponseEntity.ok(pedidoService.guardarDetalle(detallePedido));
    }

    
}
