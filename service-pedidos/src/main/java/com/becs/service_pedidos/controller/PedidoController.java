package com.becs.service_pedidos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_pedidos.model.Pedido;
import com.becs.service_pedidos.service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/pedidos")
@Tag(name = "Pedidos", description = "Operaciones relacionadas a las pedidos")
@CrossOrigin(origins = "*") 
public class PedidoController 
{
    @Autowired
    private PedidoService pedidoService;

    @Operation(summary = "Obtener todos los pedidos", description = "Retorna una lista con todos los pedidos")
    @GetMapping
    public List<Pedido> listarPedidos()
    {
        return pedidoService.listarPedidos();
    }

    @Operation(summary = "Obtener el pedido por el id", description = "Va a retornar un pedido especifico")
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id)
    {
        return pedidoService.buscarPedidoPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Elimina un pedido con el Id", description = "Va a eliminar el pedido seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id)
    {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Publicar un nuevo pedido", description = "Guarda un nuevo pedido en la base de datos")
    @PostMapping
    public ResponseEntity<Pedido> guardarPedido(@RequestBody Pedido pedido)
    {
        return ResponseEntity.ok(pedidoService.guardarPedido(pedido));
    }
    
    @Operation(summary = "Actualizar el pedido por el id", description = "Va a retornar un pedido especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizar(@PathVariable Long id, @Valid @RequestBody Pedido pedido) 
    {
    Pedido existente = pedidoService.buscarPedidoPorId(id).orElse(null);

    if (existente == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    pedido.setId(id);
    return new ResponseEntity<>(pedidoService.actualizarPedido(id, pedido), HttpStatus.OK);
    }

    
}
