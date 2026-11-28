package com.k4.proyecto_k4.mapper;

import com.k4.proyecto_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_k4.dto.response.ProductoDetalleResponseDto;
import com.k4.proyecto_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_k4.model.DetalleVenta;
import com.k4.proyecto_k4.model.Producto;
import com.k4.proyecto_k4.model.Venta;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DetalleVentaMapper {

    public DetalleVenta dtoToEntity(DetalleVentaRequestDto dto, Producto producto, Venta venta) {
        if (dto == null) return null;
        DetalleVenta detalleVenta = new DetalleVenta();
        detalleVenta.setCantidad(dto.cantidad());
        detalleVenta.setProducto(producto);
        detalleVenta.setVenta(venta);
        detalleVenta.setSubtotal(calcularSubtotal(producto, dto.cantidad()));
        return detalleVenta;
    }

    public DetalleVentaResponseDto entityToDto(DetalleVenta detalleVenta,
                                               ProductoDetalleResponseDto dtoProducto,
                                               VentaResponseDto dtoVenta) {
        if (detalleVenta == null) return null;
        return new DetalleVentaResponseDto(detalleVenta.getId(),
                detalleVenta.getCantidad(),
                detalleVenta.getSubtotal(),
                dtoProducto,
                dtoVenta);
    }

    public void updateEntityFromDto(DetalleVenta detalleVenta, DetalleVentaRequestDto dto,
                                    Producto producto, Venta venta) {
        if (dto == null || detalleVenta == null) return;
        detalleVenta.setCantidad(dto.cantidad());
        detalleVenta.setProducto(producto);
        detalleVenta.setVenta(venta);
        detalleVenta.setSubtotal(calcularSubtotal(producto, dto.cantidad()));
    }

    // subtotal = precioVenta del producto * cantidad
    private BigDecimal calcularSubtotal(Producto producto, Integer cantidad) {
        if (producto == null || cantidad == null) return null;
        return producto.getPrecioVenta().multiply(BigDecimal.valueOf(cantidad));
    }
}
