package com.becs.service_catalogo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Modelo que representa los productos y sus caracteristicas")
public class Producto 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;
    @NotBlank(message = "El nombre no puede estar en blanco")
    @Schema(description = "Nombre del producto", example = "Almendra")
    private String nombre;
    @Schema(description = "Descripcion del producto", example = "Mani tostado salado")
    private String descripcion;
    @NotNull(message = "El producto tiene que tener precio")
    @Schema(description = "Precio del producto", example = "5000")
    private Double precio;

    @NotNull(message = "El producto TIENE que tener una categoria")
    @ManyToOne(fetch = FetchType.EAGER) //Esto obliga  a traer los datos de la otra tabla
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @NotNull(message = "El producto tiene que tener una unidad de medida")
    @ManyToOne
    @JoinColumn(name = "unidad_medida_id", nullable = false)
    private UnidadMedida unidadMedida; 
}
