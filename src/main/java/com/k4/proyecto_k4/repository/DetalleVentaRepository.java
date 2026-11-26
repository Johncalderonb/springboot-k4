package com.k4.proyecto_k4.repository;

import com.k4.proyecto_k4.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    // Búsqueda / existencia / conteo
    List<DetalleVenta> findByVentaId(Long ventaId);
    boolean existsByProductoId(Long productoId);

    // Joins
    List<DetalleVenta> findByProductoNombreContainingIgnoreCase(String nombre);
    List<DetalleVenta> findByVentaCliente(Long cliente);

    // Numéricos
    List<DetalleVenta> findByCantidadGreaterThanEqual(Integer cantidad);
    List<DetalleVenta> findBySubtotalBetween(BigDecimal min, BigDecimal max);

    // Operadores lógicos
    List<DetalleVenta> findByVentaIdAndProductoId(Long ventaId, Long productoId);
    List<DetalleVenta> findByProductoIdIn(List<Long> productosIds);

    // Ordenamiento
    List<DetalleVenta> findByVentaIdOrderBySubtotalDesc(Long ventaId);
    List<DetalleVenta> findByProductoIdOrderByCantidadDesc(Long productoId);

    // Limit
    List<DetalleVenta> findTop5ByOrderByCantidadDesc();
    List<DetalleVenta> findTop10ByProductoIdOrderByIdDesc(Long productoId);

    // Query
    @Query("SELECT COALESCE(SUM(d.cantidad), 0) FROM DetalleVenta d WHERE d.producto.id = :productoId")
    Long sumarUnidadesVendidas(@Param("productoId") Long productoId);

    @Query("SELECT COALESCE(SUM(d.subtotal), 0) FROM DetalleVenta d WHERE d.venta.id = :ventaId")
    BigDecimal sumarSubtotalesDeVenta(@Param("ventaId") Long ventaId);
}
