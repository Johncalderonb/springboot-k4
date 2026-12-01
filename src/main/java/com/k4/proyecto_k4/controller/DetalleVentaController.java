package com.k4.proyecto_k4.controller;

import com.k4.proyecto_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_k4.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.k4.proyecto_k4.service.DetalleVentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/detalle
@RequestMapping("/api/detalle")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
@Tag(name = "Detalles de venta")
public class DetalleVentaController {
    private final DetalleVentaService detalleVentaService;
    @Operation(summary = "Crear detalle de venta")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Creado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos (VALIDATION_FAILED) o JSON mal escrito (BAD_REQUEST)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @PostMapping
    public ResponseEntity<DetalleVentaResponseDto> guardar(@Valid @RequestBody DetalleVentaRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleVentaService.guardar(dto));
    }
    //http://localhost:8080/api/detalle/1
    @Operation(summary = "Actualizar detalle de venta")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o el id no existe", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> update(@Valid @RequestBody DetalleVentaRequestDto dto,@PathVariable Long id){
        return ResponseEntity.ok().body(detalleVentaService.actualizar(dto,id));
    }
    @Operation(summary = "Listar detalles de venta")
    @ApiResponse(responseCode = "200", description = "Lista completa")
    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDto>> listar(){
        return ResponseEntity.ok(detalleVentaService.listar());
    }
    @Operation(summary = "Buscar detalle de venta por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Encontrado"),
            @ApiResponse(responseCode = "400", description = "El id no existe (RUN_TIME_EXCEPTION_VIOLATION)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(detalleVentaService.buscarId(id));
    }
    //http://localhost:8080/api/detalle/1
    @Operation(summary = "Eliminar detalle de venta")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Eliminado"),
            @ApiResponse(responseCode = "400", description = "El id no existe (RUN_TIME_EXCEPTION_VIOLATION)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        detalleVentaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
