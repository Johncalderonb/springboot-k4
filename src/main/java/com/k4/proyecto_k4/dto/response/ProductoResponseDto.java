package com.k4.proyecto_k4.dto.response;
// Lo que se devuelve al consultar un producto (vista completa)

import java.math.BigDecimal;

public record ProductoResponseDto(
        Long id,
        String nombre,
        String marca,
        BigDecimal precioCompra,
        BigDecimal precioVenta,
        Integer stock
) {
}
