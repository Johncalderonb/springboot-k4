package com.k4.proyecto_k4.service;

import com.k4.proyecto_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_k4.dto.response.VentaResponseDto;

import java.util.List;

// Contrato de la capa de negocio de Venta
public interface VentaService {
    VentaResponseDto guardar(VentaRequestDto dto);
    VentaResponseDto actualizar(VentaRequestDto dto, Long id);
    List<VentaResponseDto> listar();
    VentaResponseDto buscarPorId(Long id);
    void eliminar(Long id);
}
