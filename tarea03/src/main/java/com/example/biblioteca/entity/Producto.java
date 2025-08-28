package com.example.biblioteca.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@EqualsAndHashCode(callSuper=false)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "TBL_PRODUCTOS")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPRODUCTO")
    private Long id=0L;

    @Column(name = "NOMBRE", unique = true, nullable = false, length = 20)
    @NotBlank(message = "El nombre no debe estar vacío")
    @Size(min = 5, max = 20)
    private String nombre;

    @Column(name = "PRECIO", nullable = false)
    @NotNull(message = "El precio es obligatorio")
    private Double precio;

    @Column(name = "STOCK", nullable = false)
    @NotNull(message = "El stock es obligatorio")
    private Integer stock;

    @Column(name = "ESTADO", nullable = false, length = 1)
    @NotNull(message = "El estado es obligatorio")
    private Character estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDCATEGORIA", nullable = false)
    private Categoria categoria;
}
