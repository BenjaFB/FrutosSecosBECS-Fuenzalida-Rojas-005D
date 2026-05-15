package com.becs.service_proveedores.model;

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
    private Long id;
    @Column(unique = true)
    @NotBlank(message = "Tiene que tener un rut de proveedor")
    private String rut;
    @NotBlank(message = "Tiene que tener un nombre de proveedor")
    private String nombreEmpresa;
    private String razonSocial;
    @NotBlank(message = "Tiene que tener una direccion de proveedor")
    private String direccion;

    @NotNull(message = "El proveedor tiene que tener un contacto")
    @Valid
    @OneToOne(mappedBy = "proveedor", cascade = CascadeType.ALL)
    private Contacto contacto;

}
