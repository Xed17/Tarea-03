package com.example.biblioteca.mapper;

import com.example.biblioteca.dto.ProductoDTO;
import com.example.biblioteca.entity.Producto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-27T23:00:38-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class ProductoMapperImpl implements ProductoMapper {

    @Override
    public ProductoDTO toDto(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        ProductoDTO productoDTO = new ProductoDTO();

        productoDTO.setId( producto.getId() );
        productoDTO.setNombre( producto.getNombre() );
        productoDTO.setPrecio( producto.getPrecio() );
        productoDTO.setStock( producto.getStock() );
        if ( producto.getEstado() != null ) {
            productoDTO.setEstado( producto.getEstado().toString() );
        }

        return productoDTO;
    }

    @Override
    public Producto toEntity(ProductoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Producto.ProductoBuilder producto = Producto.builder();

        producto.id( dto.getId() );
        producto.nombre( dto.getNombre() );
        producto.precio( dto.getPrecio() );
        producto.stock( dto.getStock() );
        if ( dto.getEstado() != null ) {
            producto.estado( dto.getEstado().charAt( 0 ) );
        }

        return producto.build();
    }

    @Override
    public List<ProductoDTO> toDtoList(List<Producto> productos) {
        if ( productos == null ) {
            return null;
        }

        List<ProductoDTO> list = new ArrayList<ProductoDTO>( productos.size() );
        for ( Producto producto : productos ) {
            list.add( toDto( producto ) );
        }

        return list;
    }
}
