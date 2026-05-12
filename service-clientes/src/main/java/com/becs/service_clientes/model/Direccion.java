package com.becs.service_clientes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Direccion 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tiene que tener una direccion")
    @Column(nullable = false)
    private String direccion;

    @NotBlank(message = "Tiene que tener una comuna")
    @Column(nullable = false)
    private String comuna;

    @NotBlank(message = "Tiene que tener una region")
    @Column(nullable = false)
    private String region;
    
    private String referencia;
}
