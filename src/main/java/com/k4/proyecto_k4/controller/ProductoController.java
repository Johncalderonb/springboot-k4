package com.k4.proyecto_k4.controller;

import com.k4.proyecto_k4.dto.request.ActualizarNombreProductoDto;
import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_k4.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/producto
@RequestMapping("/api/producto")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;
    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(@Valid @RequestBody ProductoRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(dto));
    }
    //http://localhost:8080/api/producto/1
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(@Valid @RequestBody ProductoRequestDto dto,@PathVariable Long id){
        return ResponseEntity.ok().body(productoService.actualizar(dto,id));
    }
    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar(){
        return ResponseEntity.ok(productoService.listar());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(productoService.buscarId(id));
    }
    //http://localhost:8080/api/producto/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        productoService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    //http://localhost:8080/api/producto/1/nombre
    @PatchMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDto> actualizarSoloNombre(
            @PathVariable Long id,
            @RequestBody ActualizarNombreProductoDto dto
            ){
        return ResponseEntity.ok(productoService.actualizarNombre(id, dto.nombre()));
    }
    //http://localhost:8080/api/producto/precio-compra-mayor?precio=10000
    @GetMapping("/precio-compra-mayor")
    public ResponseEntity<List<ProductoResponseDto>> filtrarPrecioCompraMayorQue(@RequestParam BigDecimal precio){
        return ResponseEntity.ok(productoService.filtrarPrecioCompraMayorQue(precio));
    }
    //http://localhost:8080/api/producto/filtrar?nombre=papa&precio=10000&marca=campesino
    @GetMapping("/filtrar")
    public ResponseEntity<List<ProductoResponseDto>> filtrarNombrePrecioVentaMarca(@RequestParam String nombre,
                                                                                   @RequestParam BigDecimal precio,
                                                                                   @RequestParam String marca){
        return ResponseEntity.ok(productoService.filtrarNombrePrecioVentaMarca(nombre, precio, marca));
    }
}
