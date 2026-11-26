package com.k4.proyecto_k4.dto.request;
// Cuerpo de la solicitud para crear/actualizar un producto

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductoRequestDto(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede superar 50 caracteres")
        String nombre,

        @NotBlank(message = "La marca es obligatoria")
        @Size(max = 50, message = "La marca no puede superar 50 caracteres")
        String marca,

        @NotNull(message = "El precio de compra es obligatorio")
        @PositiveOrZero(message = "El precio de compra no puede ser negativo")
        BigDecimal precioCompra,

        @NotNull(message = "El precio de venta es obligatorio")
        @Positive(message = "El precio de venta debe ser mayor a cero")
        BigDecimal precioVenta,

        @NotNull(message = "El stock no puede ser nulo")
        @Digits(integer = 5, fraction = 0, message = "No se acepta stock de más de 5 dígitos")
        @PositiveOrZero(message = "El stock debe ser positivo o cero")
        Integer stock
) {
}