package com.becs.service_clientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.becs.service_clientes.model.Cliente;
import com.becs.service_clientes.service.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/clientes")
@Tag(name = "Clientes", description = "Operaciones relacionadas a los clientes")
@CrossOrigin(origins = "*") 
public class ClienteController 
{
    @Autowired
    private ClienteService clienteService;

    @Operation(summary = "Obtener todos los clientes", description = "Retorna una lista con todos los clientes")
    @GetMapping
    public List<Cliente> listar()
    {
        return clienteService.listarTodosClientes();
    }

    @Operation(summary = "Buscar al cliente por su correo",
            description = "Lo usa la tienda web para obtener el cliente del usuario conectado. Un CLIENTE solo puede buscar su propio correo")
    @GetMapping("/buscar")
    public ResponseEntity<Cliente> buscarPorMail(@RequestParam String mail, Authentication auth)
    {
        Cliente cliente = clienteService.buscarClientePorMail(mail).orElse(null);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        if (esClienteAjeno(auth, cliente)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.ok(cliente);
    }

    @Operation(summary = "Obtener al cliente por el id", description = "Va a retornar un cliente especifico")
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarporID(@Valid @PathVariable Long id, Authentication auth)
    {
        Cliente cliente = clienteService.buscarClientePorId(id).orElse(null);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        if (esClienteAjeno(auth, cliente)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.ok(cliente);
    }

    @Operation(summary = "Publicar un nuevo cliente", description = "Guarda un nuevo cliente en la base de datos")
    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente cliente, Authentication auth)
    {
        // un CLIENTE solo puede crear su propio registro (mismo correo que su cuenta)
        if (esClienteAjeno(auth, cliente)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        cliente.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.guardarCliente(cliente));
    }
    
    @Operation(summary = "Elimina un cliente con el Id", description = "Va a eliminar el cliente seleccionado de la base de datos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Valid @PathVariable Long id)
    {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Actualizar el cliente por el id", description = "Va a retornar un cliente especifico actualizado")
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id, @RequestBody Cliente cliente, Authentication auth) 
    {
        Cliente existente = clienteService.buscarClientePorId(id).orElse(null);
        if (existente == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    if (esClienteAjeno(auth, existente) || esClienteAjeno(auth, cliente)) {
        return new ResponseEntity<>(HttpStatus.FORBIDDEN);
    }
    cliente.setId(id);
    return new ResponseEntity<>(clienteService.guardarCliente(cliente), HttpStatus.OK);
    }

    /**
     * true si quien llama es solo CLIENTE (no STAFF/ADMIN/OWNER) y el cliente
     * no le pertenece: el correo de su token no coincide con el del cliente.
     */
    private boolean esClienteAjeno(Authentication auth, Cliente cliente)
    {
        if (auth == null) {
            return true;
        }
        boolean esPersonal = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(rol -> rol.equals("STAFF") || rol.equals("ADMIN") || rol.equals("OWNER"));
        if (esPersonal) {
            return false;
        }
        String correoToken = auth instanceof JwtAuthenticationToken jwt
                ? jwt.getToken().getClaimAsString("correo")
                : null;
        return correoToken == null
                || cliente.getMail() == null
                || !correoToken.equalsIgnoreCase(cliente.getMail().trim());
    }
}
