package com.k4.proyecto_k4.controller;

import com.k4.proyecto_k4.dto.request.ActualizarNombreProductoDto;
import com.k4.proyecto_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_k4.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Productos")
public class ProductoController {
    private final ProductoService productoService;
    @Operation(summary = "Crear producto")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto creado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos (VALIDATION_FAILED) o JSON mal escrito (BAD_REQUEST)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(@Valid @RequestBody ProductoRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(dto));
    }
    //http://localhost:8080/api/producto/1
    @Operation(summary = "Actualizar producto completo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o el id no existe", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(@Valid @RequestBody ProductoRequestDto dto,@PathVariable Long id){
        return ResponseEntity.ok().body(productoService.actualizar(dto,id));
    }
    @Operation(summary = "Listar productos")
    @ApiResponse(responseCode = "200", description = "Lista de productos")
    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar(){
        return ResponseEntity.ok(productoService.listar());
    }
    @Operation(summary = "Buscar producto por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "400", description = "El id no existe (RUN_TIME_EXCEPTION_VIOLATION)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(productoService.buscarId(id));
    }
    //http://localhost:8080/api/producto/1
    @Operation(summary = "Eliminar producto", description = "No deja eliminar un producto que ya esta en un detalle de venta.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado"),
            @ApiResponse(responseCode = "400", description = "El id no existe o el producto ya esta en un detalle", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        productoService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    //http://localhost:8080/api/producto/1/nombre
    @Operation(summary = "Actualizar solo el nombre del producto")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre actualizado"),
            @ApiResponse(responseCode = "400", description = "Nombre invalido o el id no existe", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @PatchMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDto> actualizarSoloNombre(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarNombreProductoDto dto
            ){
        return ResponseEntity.ok(productoService.actualizarNombre(id, dto.nombre()));
    }
    //http://localhost:8080/api/producto/precio-compra-mayor?precio=10000
    @Operation(summary = "Filtrar productos con precio de compra mayor al valor dado")
    @ApiResponse(responseCode = "200", description = "Lista de productos que cumplen el filtro")
    @GetMapping("/precio-compra-mayor")
    public ResponseEntity<List<ProductoResponseDto>> filtrarPrecioCompraMayorQue(@RequestParam BigDecimal precio){
        return ResponseEntity.ok(productoService.filtrarPrecioCompraMayorQue(precio));
    }
    //http://localhost:8080/api/producto/filtrar?nombre=papa&precio=10000&marca=campesino
    @Operation(summary = "Filtrar por nombre, precio de venta mayor y marca", description = "El nombre debe ser exacto; la marca no distingue mayusculas.")
    @ApiResponse(responseCode = "200", description = "Lista de productos que cumplen el filtro")
    @GetMapping("/filtrar")
    public ResponseEntity<List<ProductoResponseDto>> filtrarNombrePrecioVentaMarca(@RequestParam String nombre,
                                                                                   @RequestParam BigDecimal precio,
                                                                                   @RequestParam String marca){
        return ResponseEntity.ok(productoService.filtrarNombrePrecioVentaMarca(nombre, precio, marca));
    }
}
