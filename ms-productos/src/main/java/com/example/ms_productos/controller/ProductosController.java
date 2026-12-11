package com.example.ms_productos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import com.example.ms_productos.dto.ApiResponse;
import com.example.ms_productos.dto.ProductosDTO;
import com.example.ms_productos.model.Productos;
import com.example.ms_productos.service.ProductosService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Productos", description = "Operaciones relacionadas con Productos")
@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
public class ProductosController {
    private final ProductosService productosService;

    @Operation(
        summary = "Crear Productos",
        description = "Registrar un nuevo Producto en el sistema. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Productos creado exitosamente"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado (Se requiere rol ADMIN)")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Productos>> crear(@Valid @RequestBody ProductosDTO dto) {

        Productos productos = productosService.crear(dto);
        return ResponseEntity.status(201).body(
                ApiResponse.<Productos>builder()
                        .success(true)
                        .message("Producto creado")
                        .data(productos)
                        .build()
        );
    }

    @Operation(
        summary = "Listar Productos",
        description = "Retorna todos los autores registrados. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Listado obtenido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR','USER')")
    public ResponseEntity<ApiResponse<List<Productos>>> listar() {

        return ResponseEntity.ok(
                ApiResponse.<List<Productos>>builder()
                        .success(true)
                        .message("Listado obtenido")
                        .data(productosService.listar())
                        .build()
        );
    }

    @Operation(
        summary = "Obtener Productos por id",
        description = "Busca y retorna los datos de un Producto mediante su identificador único (RUN). Requiere rol USER o ADMIN."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Producto obtenido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Producto no encontrada")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR','USER')")
    public ResponseEntity<ApiResponse<Productos>> obtener(
            @Parameter(description = "Identificador único del Producto (id)", example = "12345")
            @PathVariable Long id) {

        Productos productos = productosService.obtener(id);

        return ResponseEntity.ok(
                ApiResponse.<Productos>builder()
                        .success(true)
                        .message("Productos obtenido")
                        .data(productos)
                        .build()
        );
    }

    @Operation(
            summary = "Actualizar Producto por id",
            description = "Modifica los datos de un Producto existente. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Producto actualizada con éxito"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Datos de actualización inválidos"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Productos no encontrada")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public ResponseEntity<ApiResponse<Productos>> actualizar(
            @Parameter(description = "Identificador único del Producto (id)", example = "12345")
            @PathVariable Long id,
            @Valid @RequestBody ProductosDTO dto) {

        Productos productos = productosService.actualizar(id, dto);

        return ResponseEntity.ok(
                ApiResponse.<Productos>builder()
                        .success(true)
                        .message("Producto actualizado")
                        .data(productos)
                        .build()
        );
    }

    @Operation(
            summary = "Eliminar Producto por Run",
            description = "Elimina o deja sin efecto Producto del sistema. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Productos eliminado con éxito"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Productos no encontrada")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> eliminar(
            @Parameter(description = "Identificador único del Producto (id)", example = "12345")
            @PathVariable Long id) {

        productosService.eliminar(id);

        return ResponseEntity.status(200).body(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Producto eliminado")
                        .build()
        );
    }
}