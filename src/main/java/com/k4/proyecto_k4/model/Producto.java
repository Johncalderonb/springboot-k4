package com.k4.proyecto_k4.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table
@Setter @Getter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (nullable = false, length = 50)
    private String nombre;
    @Column (nullable = false, length = 50)
    private String marca;
    @Column (nullable = false, name = "precio_compra")
    private BigDecimal precioCompra;
    @Column (nullable = false, name = "precio_venta")
    private BigDecimal precioVenta;
    @Column (nullable = false)
    private Integer stock;
}
