package com.k4.proyecto_k4.dto.response;
// Lo que se devuelve al consultar una venta

import java.math.BigDecimal;

public record VentaResponseDto(
        Long id,
        Long cliente,
        BigDecimal total,
        BigDecimal vueltos
) {
}
