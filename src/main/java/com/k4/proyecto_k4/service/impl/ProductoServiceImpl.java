package com.k4.proyecto_k4.service.impl;

import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_k4.mapper.ProductoMapper;
import com.k4.proyecto_k4.model.Producto;
import com.k4.proyecto_k4.repository.DetalleVentaRepository;
import com.k4.proyecto_k4.repository.ProductoRepository;
import com.k4.proyecto_k4.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final DetalleVentaRepository detalleVentaRepository;

    @Override
    public ProductoResponseDto guardar(ProductoRequestDto dto) {
        return productoMapper.entityToDto(productoRepository.save(productoMapper.dtoToEntity(dto)));
    }

    @Override
    public ProductoResponseDto actualizar(ProductoRequestDto dto, Long id) {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productoMapper.updateEntityFromDto(dto, producto);
        Producto productoUpdate = productoRepository.save(producto);
        return productoMapper.entityToDto(productoUpdate);
    }

    @Override
    public List<ProductoResponseDto> listar() {
       return productoRepository.findAll().stream().map(productoMapper::entityToDto).toList();
    }

    @Override
    public ProductoResponseDto buscarId(Long id) {
        Producto p = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado!"));
        return productoMapper.entityToDto(p);
    }

    @Override
    public void eliminar(Long id) {
        if (detalleVentaRepository.existsByProductoId(id))
            throw new RuntimeException("Error, el producto ya existe en un detalle.");
        Producto p = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto a eliminar no encontrado!"));
        productoRepository.delete(p);
    }

    @Override
    public ProductoResponseDto actualizarNombre(Long id, String nuevoNombre) {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no existe"));
        producto.setNombre(nuevoNombre);
        return productoMapper.entityToDto(productoRepository.save(producto));
    }

    @Override
    public List<ProductoResponseDto> filtrarPrecioCompraMayorQue(BigDecimal precio) {
        return productoRepository.findByPrecioCompraGreaterThan(precio).stream().map(productoMapper::entityToDto).toList();
    }

    @Override
    public List<ProductoResponseDto> filtrarNombrePrecioVentaMarca(String nombre, BigDecimal precio, String marca) {
        return productoRepository.findByNombreAndPrecioVentaGreaterThanAndMarcaIgnoreCase(
                        nombre, precio, marca)
                .stream().map(productoMapper::entityToDto).toList();
    }
}
