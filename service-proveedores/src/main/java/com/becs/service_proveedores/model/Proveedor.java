package com.becs.service_proveedores.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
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
public class Proveedor 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;
    @Column(unique = true)
    @NotBlank(message = "Tiene que tener un rut de proveedor")
    @Schema(description = "RUT del proveedor" , example = "11222333-4")
    private String rut;
    @NotBlank(message = "Tiene que tener un nombre de proveedor")
    @Schema(description = "Nombre de la empresa que maneja/trabaja" , example = "Frutos del valle")
    private String nombreEmpresa;
    @Schema(description = "Nombre oficial de la empresa" , example = "Agricola Valle central")
    private String razonSocial;
    @NotBlank(message = "Tiene que tener una direccion de proveedor")
    @Schema(description = "Direccion del proveedor de los productos" , example = "Ruta 5 Sur km 180")
    private String direccion;

    @NotNull(message = "El proveedor tiene que tener un contacto")
    @Valid
    @OneToOne(mappedBy = "proveedor", cascade = CascadeType.ALL)
    private Contacto contacto;

}
