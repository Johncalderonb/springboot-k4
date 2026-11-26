package com.k4.proyecto_k4.service.impl;

import com.k4.proyecto_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_k4.mapper.VentaMapper;
import com.k4.proyecto_k4.model.Venta;
import com.k4.proyecto_k4.repository.VentaRepository;
import com.k4.proyecto_k4.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {
    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;

    @Override
    public VentaResponseDto guardar(VentaRequestDto dto) {
        return ventaMapper.entityToDto(ventaRepository.save(ventaMapper.dtoToEntity(dto)));
    }

    @Override
    public VentaResponseDto actualizar(VentaRequestDto dto, Long id) {
        Venta venta = ventaRepository.findById(id).orElseThrow(() -> new RuntimeException("No existe la venta con el id: " + id));
        ventaMapper.updateEntityFromDto(dto, venta);
        Venta ventaUpdate = ventaRepository.save(venta);
        return ventaMapper.entityToDto(ventaUpdate);
    }

    @Override
    public List<VentaResponseDto> listar() {
        return ventaRepository.findAll().stream().map(ventaMapper::entityToDto).toList();
    }

    @Override
    public VentaResponseDto buscarPorId(Long id) {
        Venta v = ventaRepository.findById(id).orElseThrow(() -> new RuntimeException("Venta no encontrada"));
        return ventaMapper.entityToDto(v);
    }

    @Override
    public void eliminar(Long id) {
        Venta v = ventaRepository.findById(id).orElseThrow(() -> new RuntimeException("Venta a eliminar no encontrada"));
        ventaRepository.delete(v);
    }
}
