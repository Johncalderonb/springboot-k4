package com.k4.proyecto_k4.exception;

import java.time.LocalDateTime;

/**
 * {
 *     "timestamp": 2012...,
 *     "status":...,
 *     "message"...,
 *     "errorCode:...
 * }
 */
public record ErrorResponse
        (LocalDateTime timestamp, int status, String message, String errorCode)
{
}
