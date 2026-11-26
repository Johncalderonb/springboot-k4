package com.k4.proyecto_k4.dto.response;
// Lo que se devuelve al consultar un detalle de venta
/*
 * Forma plana (como queda en la tabla detalle_venta):
 * {
 *   "id": 56,
 *   "cantidad": 2,
 *   "subtotal": 55000,
 *   "productoId": 4,
 *   "ventaId": 5
 * }
 *
 * Forma de este response (con producto y venta anidados):
 * {
 *   "id": 56,
 *   "cantidad": 2,
 *   "subtotal": 55000,
 *   "producto": {
 *       "id": 4,
 *       "nombre": "papa",
 *       "marca": "campesino",
 *       "precioVenta": 22500
 *   },
 *   "venta": {
 *       "id": 5,
 *       "cliente": 98,
 *       "total": 55000,
 *       "vueltos": 45000
 *   }
 * }
 */

import java.math.BigDecimal;

public record DetalleVentaResponseDto(
        Long id,
        Integer cantidad,
        BigDecimal subtotal,
        ProductoDetalleResponseDto producto,
        VentaResponseDto venta
) {
}
