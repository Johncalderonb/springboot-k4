package com.k4.proyecto_k4.service.impl;

import com.k4.proyecto_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_k4.mapper.DetalleVentaMapper;
import com.k4.proyecto_k4.mapper.ProductoMapper;
import com.k4.proyecto_k4.mapper.VentaMapper;
import com.k4.proyecto_k4.model.DetalleVenta;
import com.k4.proyecto_k4.model.Producto;
import com.k4.proyecto_k4.model.Venta;
import com.k4.proyecto_k4.repository.DetalleVentaRepository;
import com.k4.proyecto_k4.repository.ProductoRepository;
import com.k4.proyecto_k4.repository.VentaRepository;
import com.k4.proyecto_k4.service.DetalleVentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleVentaServiceImpl implements DetalleVentaService {
    private final DetalleVentaRepository detalleVentaRepository;
    private final DetalleVentaMapper detalleVentaMapper;
    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final VentaMapper ventaMapper;

    @Override
    public DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto) {
        Producto producto = productoRepository.findById(dto.productoId()).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        Venta venta = ventaRepository.findById(dto.ventaId()).orElseThrow(() -> new RuntimeException("Venta no encontrada"));
        DetalleVenta detalleVenta = detalleVentaMapper.dtoToEntity(dto, producto, venta);
        //Una vez creada la entidad pasamos a insertar con JPA e Hibernate
        DetalleVenta detalleVentaInsertado = detalleVentaRepository.save(detalleVenta);
        //Vamos a armar los subjson.
        ProductoDetalleResponseDto dtoProducto = productoMapper.entityToDtoDetalle(detalleVentaInsertado.getProducto());
        VentaResponseDto dtoVenta = ventaMapper.entityToDto(detalleVentaInsertado.getVenta());
        //Se transforma todo en el json de respuesta
        return detalleVentaMapper.entityToDto(detalleVentaInsertado, dtoProducto, dtoVenta);
    }

    @Override
    public DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id) {
        DetalleVenta detalleVentaDB = detalleVentaRepository.findById(id).orElseThrow(() -> new RuntimeException("Detalle no existe"));
        //Lo que necesito para poder actualizar la entidad desde el dto.
        Producto productoNew = productoRepository.findById(dto.productoId()).orElseThrow(() ->
                new RuntimeException("Producto a actualizar no existe"));
        Venta ventaNew = ventaRepository.findById(dto.ventaId()).orElseThrow(() ->
                new RuntimeException("Venta a actualizar no existe"));
        detalleVentaMapper.updateEntityFromDto(detalleVentaDB, dto, productoNew, ventaNew);

        DetalleVenta detalleVentaActualizado = detalleVentaRepository.save(detalleVentaDB);

        return detalleVentaMapper.entityToDto(detalleVentaActualizado,
                productoMapper.entityToDtoDetalle(productoNew),
                ventaMapper.entityToDto(ventaNew));
    }

    @Override
    public void eliminar(Long id) {
        DetalleVenta detalleVentaDB = detalleVentaRepository.findById(id).orElseThrow(() -> new RuntimeException("Detalle a eliminar no existe"));
        detalleVentaRepository.delete(detalleVentaDB);
    }

    @Override
    public List<DetalleVentaResponseDto> listar() {
        return detalleVentaRepository.findAll().stream().map(dv ->
                detalleVentaMapper.entityToDto(dv,
                        productoMapper.entityToDtoDetalle(dv.getProducto()),
                        ventaMapper.entityToDto(dv.getVenta()))).toList();
    }

    @Override
    public DetalleVentaResponseDto buscarId(Long id) {
        DetalleVenta detalleVentaDB = detalleVentaRepository.findById(id).orElseThrow(() -> new RuntimeException("Detalle no existe"));
        return detalleVentaMapper.entityToDto(detalleVentaDB,
                productoMapper.entityToDtoDetalle(detalleVentaDB.getProducto()),
                ventaMapper.entityToDto(detalleVentaDB.getVenta()));
    }
}
