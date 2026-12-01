package com.k4.proyecto_k4.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * {
 *     "timestamp": 2012...,
 *     "status":...,
 *     "message"...,
 *     "errorCode:...
 * }
 */
@Schema(description = "Respuesta de error que devuelve el GlobalExceptionHandler")
public record ErrorResponse
        (@Schema(example = "2026-11-30T20:00:00") LocalDateTime timestamp,
         @Schema(example = "400") int status,
         @Schema(example = "Producto no encontrado!") String message,
         @Schema(example = "RUN_TIME_EXCEPTION_VIOLATION") String errorCode)
{
}
