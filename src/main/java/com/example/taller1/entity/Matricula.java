package com.example.taller1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La marca es obligatoria")
    private String marca;

    @NotNull
    @Pattern(regexp = "^[A-Z]{3}-\\d{3,4}$", message = "Formato requerido: AAA-1234")
    private String placa;

    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;

    @Min(1900) @Max(2026)
    private int anio;

    @NotBlank(message = "El color es obligatorio")
    private String color;
}