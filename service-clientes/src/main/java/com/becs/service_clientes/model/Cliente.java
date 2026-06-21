package com.becs.service_clientes.model;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;
    @Column(nullable = false)
    @Schema(description = "Nombre del cliente" , example = "Felipe")
    private String nombre;
    @Column(nullable = false)
    @Schema(description = "Apellido del cliente" , example = "Perez")
    private String apellido;
    @Column(unique = true)
    @Schema(description = "Telefono de contacto del cliente" , example = "+56926587894")
    private String telefono;
    @Email(message = "Tiene que ingresar un mail valido")
    @Schema(description = "Correo del cliente" , example = "fran.men@gmail.com")
    private String mail;
    @Column(nullable = false)
    @Schema(description = "Fecha en la comenzo a comprar" , example = "2024/05/20")
    private LocalDate fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "direccion_id")
    private Direccion direccion;
}

