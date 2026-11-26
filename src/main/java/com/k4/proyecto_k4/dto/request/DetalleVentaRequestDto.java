package com.k4.proyecto_k4.dto.request;
// Cuerpo de la solicitud para agregar un producto a una venta
// El subtotal NO se recibe: se calcula en el service (precioVenta * cantidad)

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DetalleVentaRequestDto(
        @NotNull(message = "La cantidad no puede ser nula")
        @Positive(message = "La cantidad debe ser mayor a cero")
        Integer cantidad,

        @NotNull(message = "El producto no puede ser nulo")
        Long productoId,

        @NotNull(message = "La venta no puede ser nula")
        Long ventaId
) {
}
