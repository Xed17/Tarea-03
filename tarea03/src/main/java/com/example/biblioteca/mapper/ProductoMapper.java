package com.example.biblioteca.mapper;

import com.example.biblioteca.dto.ProductoDTO;
import com.example.biblioteca.entity.Producto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductoMapper {
    ProductoDTO toDto(Producto producto);
    Producto toEntity(ProductoDTO dto);
    List<ProductoDTO> toDtoList(List<Producto> productos);
}
