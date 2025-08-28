package com.example.biblioteca.service.general.impl;

import com.example.biblioteca.dto.ProductoDTO;
import com.example.biblioteca.entity.Categoria;
import com.example.biblioteca.entity.Producto;
import com.example.biblioteca.mapper.ProductoMapper;
import com.example.biblioteca.repository.CategoriaRepository;
import com.example.biblioteca.repository.ProductoRepository;
import com.example.biblioteca.service.general.service.ProductoService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final CategoriaRepository categoriaRepository;

    @Override
    public List<ProductoDTO> findAll() throws ServiceException {
        List<Producto> list = productoRepository.findAll();
        return list.stream().map(l->productoMapper.toDto(l)).collect(Collectors.toList());
    }

    @Override
    public Optional<ProductoDTO> findById(long id) throws ServiceException {
        return productoRepository.findById(id).map(l->productoMapper.toDto(l));
    }

    @Override
    public List<ProductoDTO> findByObject(ProductoDTO productoDTO) throws ServiceException {
        return List.of();
    }

    @Override
    public ProductoDTO save(ProductoDTO productoDTO) throws ServiceException {
        return productoMapper.toDto(productoRepository.save(productoMapper.toEntity(productoDTO)));
    }

    @Override
    public ProductoDTO update(ProductoDTO productoDTO) throws ServiceException {
        Optional<Producto> producto = productoRepository.findById(productoDTO.getId());
        if (producto.isPresent()) {
            Producto pro = new Producto();
            pro.setNombre(productoDTO.getNombre());
            pro.setPrecio(productoDTO.getPrecio());
            pro.setStock(productoDTO.getStock());
            Categoria categoria = categoriaRepository.findById(productoDTO.getCategoriaId())
                    .orElseThrow(() -> new ServiceException("Categoría no encontrada con id " + productoDTO.getCategoriaId()));
            pro.setCategoria(categoria);
            pro.setEstado(productoDTO.getEstado().charAt(0));
            pro.setId(productoDTO.getId());
            return productoMapper.toDto(productoRepository.save(pro));
        }
        return null;
    }

    @Override
    @Transactional
    public void deleteLogic(Long id) throws ServiceException {
        try {
            Producto producto = productoRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("El producto con id " + id + " no existe"));
            producto.setEstado('I');
            productoRepository.save(producto);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al intentar eliminar la categoría con id " + id, e);
        }
    }
}
