package com.k4.proyecto_k4.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(description = "Datos para agregar un producto a una venta")
public record DetalleVentaRequestDto(
        @Schema(description = "Unidades vendidas", example = "2")
        @NotNull(message = "La cantidad no puede ser nula")
        @Positive(message = "La cantidad debe ser positiva")
        Integer cantidad,
        @Schema(description = "Subtotal del detalle (precio de venta x cantidad)", example = "2400000")
        @NotNull(message = "El subtotal no puede ser nulo")
        @Positive(message = "El subtotal de compra debe ser positivo")
        BigDecimal subtotal,
        @Schema(description = "Id del producto vendido", example = "3")
        @NotNull(message = "El id del producto no puede ser nulo")
        @Positive(message = "El id del producto debe ser positivo")
        Long productoId,
        @Schema(description = "Id de la venta", example = "1")
        @NotNull(message = "El id de la venta no puede ser nulo")
        @Positive(message = "El id de la venta debe ser positivo")
        Long ventaId
){
}
