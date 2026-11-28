package com.k4.proyecto_k4.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "venta")
@Setter @Getter
@AllArgsConstructor @NoArgsConstructor
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private BigDecimal total;
    @Column(nullable = false)
    private Long cliente;
    @Column(nullable = false)
    private BigDecimal vueltos;
}
