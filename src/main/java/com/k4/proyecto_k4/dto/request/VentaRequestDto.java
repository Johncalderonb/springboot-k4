package com.k4.proyecto_k4.dto.request;
// Cuerpo de la solicitud para registrar una venta

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record VentaRequestDto(
        @NotNull(message = "El total no puede ser nulo")
        @Positive(message = "El total debe ser positivo")
        BigDecimal total,

        Long cliente,

        @NotNull(message = "Los vueltos no pueden ser nulos")
        @PositiveOrZero(message = "Los vueltos deben ser positivos o cero")
        BigDecimal vueltos
) {
}
