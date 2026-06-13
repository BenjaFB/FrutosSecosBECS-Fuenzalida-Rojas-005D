package com.becs.service_proveedores.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contacto 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @Column(unique = true)
    @NotBlank(message = "Telefono obligatorio")
    @Schema(description = "Telefono de contacto del proveedor" , example = "+56988776655")
    private String telefono;
    
    @Column(unique = true)
    @Email(message = "Formato de mail incorrecto")
    @Schema(description = "Correo para contactar al proveedor" , example = "ventas@vent.com")
    private String mail;

    @OneToOne
    @JoinColumn(name = "proveedor_id", unique = true)
    @JsonIgnore
    private Proveedor proveedor;
}
