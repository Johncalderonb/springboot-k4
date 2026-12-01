package com.k4.proyecto_k4.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Schema(description = "Datos para crear o actualizar una venta")
public record VentaRequestDto(
        @Schema(description = "Total de la venta", example = "2400000")
        @NotNull(message = "El total no puede ser nulo")
        @Positive(message = "El total debe ser positivo")
        BigDecimal total,

        @Schema(description = "Id del cliente", example = "101")
        @NotNull(message = "El cliente no puede ser nulo")
        @Positive(message = "El id del cliente debe ser positivo")
        Long cliente,

        @Schema(description = "Vueltos entregados al cliente", example = "100000")
        @NotNull(message = "Los vueltos no pueden ser nulos")
        @PositiveOrZero(message = "Los vueltos deben ser positivos o cero")
        BigDecimal vueltos
) {
}
