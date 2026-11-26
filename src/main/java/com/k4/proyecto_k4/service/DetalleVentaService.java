package com.k4.proyecto_k4.service;

import com.k4.proyecto_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_k4.dto.response.DetalleVentaResponseDto;

import java.util.List;

// Contrato de la capa de negocio de DetalleVenta
public interface DetalleVentaService {
    DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto);
    DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id);
    List<DetalleVentaResponseDto> listar();
    DetalleVentaResponseDto buscarPorId(Long id);
    void eliminar(Long id);
}
