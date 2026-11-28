package com.k4.proyecto_k4.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ActualizarNombreProductoDto(
        @NotNull(message = "El nombre no puede ser nulo")
        @NotBlank(message = "El nombre debe tener un valor")
        @Size(min = 2, max = 50, message = "El nombre debe estar en 2 y 50 caracteres")
        String nombre) {
}
