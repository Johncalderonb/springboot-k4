package com.k4.proyecto_k4.dto.response;
// Vista resumida del producto que va dentro del detalle de venta
// (no muestra precioCompra ni stock)

import java.math.BigDecimal;

public record ProductoDetalleResponseDto(
        Long id,
        String nombre,
        String marca,
        BigDecimal precioVenta
) {
}
