package com.k4.proyecto_k4.controller;

import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_k4.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

// Capa web: recibe las peticiones HTTP y responde en JSON
@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // GET http://localhost:8080/productos
    @GetMapping
    public List<ProductoResponseDto> listar() {
        return productoService.listar();
    }

    // GET http://localhost:8080/productos/1
    @GetMapping("/{id}")
    public ProductoResponseDto buscar(@PathVariable Long id) {
        return productoService.buscarId(id);
    }

    // POST http://localhost:8080/productos  (body JSON)
    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(@Valid @RequestBody ProductoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(dto));
    }

    // PUT http://localhost:8080/productos/1  (body JSON)
    @PutMapping("/{id}")
    public ProductoResponseDto actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequestDto dto) {
        return productoService.actualizar(dto, id);
    }

    // DELETE http://localhost:8080/productos/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // GET http://localhost:8080/productos/precio-compra-mayor?precio=10000
    @GetMapping("/precio-compra-mayor")
    public List<ProductoResponseDto> filtrarPrecioCompraMayorQue(@RequestParam BigDecimal precio) {
        return productoService.filtrarPrecioCompraMayorQue(precio);
    }

    // GET http://localhost:8080/productos/filtrar?nombre=papa&precio=10000&marca=campesino
    @GetMapping("/filtrar")
    public List<ProductoResponseDto> filtrarNombrePrecioVentaMarca(@RequestParam String nombre,
                                                                   @RequestParam BigDecimal precio,
                                                                   @RequestParam String marca) {
        return productoService.filtrarNombrePrecioVentaMarca(nombre, precio, marca);
    }
}
