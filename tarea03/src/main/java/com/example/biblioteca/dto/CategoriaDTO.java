package com.example.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaDTO{
    private Long id;

    @NotBlank(message = "{NotBlank.categoriaDTO.descripcion}")
    @Size(max=20, message = "{Size.categoriaDTO.descripcion}")
    private String descripcion;
}

