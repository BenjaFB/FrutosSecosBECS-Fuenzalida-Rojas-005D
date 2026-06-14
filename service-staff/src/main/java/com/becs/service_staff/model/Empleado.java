package com.becs.service_staff.model;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID unico autoincremental" , example = "1")
    private Long id;

    @NotBlank(message = "El RUT del empleado es obligatorio")
    @Column(nullable = false, unique = true)
    @Schema(description = "Rut del empleado" , example = "19.985.651-3")
    private String rut;

    @NotBlank(message = "El nombre del empleado es obligatorio")
    @Column(nullable = false)
    @Schema(description = "Nombre del empleado" , example = "Matias")
    private String nombre;

    @NotBlank(message = "El apellido del empleado es obligatorio")
    @Column(nullable = false)
    @Schema(description = "Apellido del empleado" , example = "Rojas")
    private String apellido;

    @NotBlank(message = "El teléfono del empleado es obligatorio")
    @Schema(description = "Telefono del empleado" , example = "912345678")
    private String telefono;

    @Email(message = "El correo electrónico no tiene un formato válido")
    @NotBlank(message = "El correo electrónico es obligatorio")
    @Column(nullable = false, unique = true)
    @Schema(description = "Email del empleado" , example = "rojas@noduoc.cl")
    private String mail;

    @NotNull(message = "La fecha de ingreso es obligatoria")
    @Column(nullable = false)
    @Schema(description = "Fecha de ingreso a la base de datos" , example = "2026-06-15")
    private LocalDate fechaIngreso;
    @Schema(description = "Fecha de ingreso a la base de datos" , example = "2026-08-15")
    private LocalDate fechaTermino;

    @Column(nullable = false)
    @Schema(description = "Verifica si el empleado es activo o no" , example = "false")
    private Boolean activo = true;

    /*
     * Relación lógica con service-autenticador.
     * No se usa relación JPA porque Usuario pertenece a otro microservicio.
     */
    @Schema(description = "Indica el id de usuario del empleado" , example = "1")
    private Long usuarioId;

    @Valid
    @NotNull(message = "El empleado debe tener un cargo asociado")
    @ManyToOne
    @JoinColumn(name = "cargo_id", nullable = false)
    @Schema(description = "Datos del cargo asignado al empleado" , example = "supervisor")
    private Cargo cargo;
}
