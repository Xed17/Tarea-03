package com.example.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {
    private Long id;

    @NotBlank(message = "{NotBlank.productoDTO.nombre}")
    @Size(max = 20, message = "{Size.productoDTO.nombre}")
    private String nombre;

    @NotNull(message = "{NotNull.productoDTO.precio}")
    private Double precio;

    @NotNull(message = "{NotNull.productoDTO.stock}")
    private Integer stock;

    @NotNull(message = "{NotNull.productoDTO.categoriaId}")
    private Long categoriaId;

    @NotNull(message = "{NotNull.productoDTO.estado}")
    @Pattern(regexp = "^[AI]$", message = "{Pattern.productoDTO.estado}")
    private String estado;
}
