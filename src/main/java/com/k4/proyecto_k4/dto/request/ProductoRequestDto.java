package com.k4.proyecto_k4.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

//Armo el body o el cuerpo de la solicitud tipo request.
//con la finalidad de que, sea cual sea el formato que escojan (xml, text, Json)
//sigan siempre los parametros o argumentos establecidos
public record ProductoRequestDto(
        @NotBlank(message = "El nombre debe tener un valor")
        @Size(min = 2, max = 50, message = "El nombre debe estar en 2 y 50 caracteres")
        String nombre,
        @NotBlank(message = "La marca debe tener un valor")
        @Size(min = 2, max = 50, message = "La marca debe estar en 2 y 50 caracteres")
        String marca,
        @NotNull(message = "El precio de compra no puede ser nulo")
        @Positive(message = "El precio de compra debe ser positivo")
        BigDecimal precioCompra,
        @NotNull(message = "El precio de venta no puede ser nulo")
        @Positive(message = "El precio de venta debe ser positivo")
        BigDecimal precioVenta,
        @NotNull(message = "El stock no puede ser nulo")
        @Digits(integer = 5, fraction = 0, message = "No se aceptan stock de mas de 5 digitos")
        @PositiveOrZero(message = "El stock debe ser positivo o cero")
        Integer stock
) {
}
