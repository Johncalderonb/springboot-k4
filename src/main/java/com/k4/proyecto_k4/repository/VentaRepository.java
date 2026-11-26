package com.k4.proyecto_k4.repository;

import com.k4.proyecto_k4.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    // Búsqueda / existencia / conteo
    List<Venta> findByCliente(Long cliente);
    long countByCliente(Long cliente);

    // Numéricos
    List<Venta> findByTotalGreaterThanEqual(BigDecimal total);
    List<Venta> findByTotalBetween(BigDecimal min, BigDecimal max);

    // Operadores lógicos
    List<Venta> findByClienteAndTotalGreaterThan(Long cliente, BigDecimal total);
    List<Venta> findByClienteIn(List<Long> clientes);

    // Ordenamiento
    List<Venta> findByClienteOrderByTotalDesc(Long cliente);
    List<Venta> findAllByOrderByIdDesc();

    // Limit
    Optional<Venta> findTopByOrderByTotalDesc();
    List<Venta> findTop5ByOrderByIdDesc();

    // Query
    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v")
    BigDecimal sumarTotalVendido();

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v WHERE v.cliente = :cliente")
    BigDecimal sumarTotalPorCliente(@Param("cliente") Long cliente);
}
