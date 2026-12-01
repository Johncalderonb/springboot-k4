package com.k4.proyecto_k4.controller;

import com.k4.proyecto_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_k4.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.k4.proyecto_k4.service.VentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/venta
@RequestMapping("/api/venta")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
@Tag(name = "Ventas")
public class VentaController {
    private final VentaService ventaService;
    @Operation(summary = "Crear venta")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Creado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos (VALIDATION_FAILED) o JSON mal escrito (BAD_REQUEST)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @PostMapping
    public ResponseEntity<VentaResponseDto> crear(@Valid @RequestBody VentaRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.guardar(dto));
    }
    //http://localhost:8080/api/venta/1
    @Operation(summary = "Actualizar venta")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos o el id no existe", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @PutMapping("/{id}")
    public ResponseEntity<VentaResponseDto> update(@Valid @RequestBody VentaRequestDto dto,@PathVariable Long id){
        return ResponseEntity.ok().body(ventaService.actualizar(dto,id));
    }
    @Operation(summary = "Listar ventas")
    @ApiResponse(responseCode = "200", description = "Lista completa")
    @GetMapping
    public ResponseEntity<List<VentaResponseDto>> listar(){
        return ResponseEntity.ok(ventaService.listar());
    }
    @Operation(summary = "Buscar venta por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Encontrado"),
            @ApiResponse(responseCode = "400", description = "El id no existe (RUN_TIME_EXCEPTION_VIOLATION)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @GetMapping("/{id}")
    public ResponseEntity<VentaResponseDto> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(ventaService.buscarId(id));
    }
    //http://localhost:8080/api/venta/1
    @Operation(summary = "Eliminar venta")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Eliminado"),
            @ApiResponse(responseCode = "400", description = "El id no existe (RUN_TIME_EXCEPTION_VIOLATION)", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        ventaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
