package com.k4.proyecto_k4.mapper;

import com.k4.proyecto_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {

    public Venta dtoToEntity(VentaRequestDto dto) {
        if (dto == null) return null;
        Venta v = new Venta();
        v.setTotal(dto.total());
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
        return v;
    }

    public VentaResponseDto entityToDto(Venta venta) {
        if (venta == null) return null;
        return new VentaResponseDto(venta.getId(),
                venta.getCliente(),
                venta.getTotal(),
                venta.getVueltos());
    }

    public void updateEntityFromDto(VentaRequestDto dto, Venta v) {
        if (dto == null || v == null) return;
        v.setTotal(dto.total());
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
    }
}
