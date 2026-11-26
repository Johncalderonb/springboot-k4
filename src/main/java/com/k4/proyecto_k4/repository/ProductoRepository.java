package com.k4.proyecto_k4.repository;

import com.k4.proyecto_k4.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Búsqueda / existencia / conteo
    List<Producto> findByMarca(String marca);
    boolean existsByNombreIgnoreCase(String nombre);

    // Numéricos
    List<Producto> findByPrecioVentaBetween(BigDecimal min, BigDecimal max);
    List<Producto> findByStockLessThan(Integer stock);
    List<Producto> findByPrecioCompraGreaterThan(BigDecimal precio);

    // Strings
    List<Producto> findByNombreContainingIgnoreCase(String texto);
    List<Producto> findByMarcaStartingWith(String inicio);

    // Operadores lógicos
    List<Producto> findByMarcaAndStockGreaterThan(String marca, Integer stock);
    List<Producto> findByIdIn(List<Long> ids);
    List<Producto> findByNombreAndPrecioVentaGreaterThanAndMarcaIgnoreCase(String nombre, BigDecimal precio, String marca);

    // Ordenamiento
    List<Producto> findByMarcaOrderByPrecioVentaAsc(String marca);
    List<Producto> findAllByOrderByNombreAsc();

    // Limit
    Optional<Producto> findTopByOrderByPrecioVentaDesc();
    List<Producto> findTop5ByOrderByStockAsc();

    // Query
    @Query("SELECT p FROM Producto p WHERE p.stock <= :limite ORDER BY p.stock ASC")
    List<Producto> buscarStockBajo(@Param("limite") Integer limite);

    @Query("SELECT p FROM Producto p WHERE (p.precioVenta - p.precioCompra) >= :ganancia")
    List<Producto> buscarPorGananciaMinima(@Param("ganancia") BigDecimal ganancia);
}
