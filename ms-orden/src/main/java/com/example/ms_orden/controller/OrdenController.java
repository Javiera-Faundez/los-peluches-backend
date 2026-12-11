package com.example.ms_orden.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import com.example.ms_orden.dto.ApiResponse;
import com.example.ms_orden.dto.OrdenDTO;
import com.example.ms_orden.model.Orden;
import com.example.ms_orden.service.OrdenService;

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

@Tag(name = "Ordenes", description = "Operaciones relacionadas con Ordenes")
@RestController
@RequestMapping("/api/v1/ordenes")
@RequiredArgsConstructor
public class OrdenController {
    private final OrdenService ordenService;

    @Operation(
        summary = "Crear Ordenes",
        description = "Registrar una nueva Orden en el sistema. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Ordenes creado exitosamente"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado (Se requiere rol ADMIN)")
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR','USER')")
    public ResponseEntity<ApiResponse<Orden>> crear(@Valid @RequestBody OrdenDTO dto) {

        Orden orden = ordenService.crear(dto);
        return ResponseEntity.status(201).body(
                ApiResponse.<Orden>builder()
                        .success(true)
                        .message("Orden creado")
                        .data(orden)
                        .build()
        );
    }

    @Operation(
        summary = "Listar Ordenes",
        description = "Retorna todos los autores registrados. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Listado obtenido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR','USER')")
    public ResponseEntity<ApiResponse<List<Orden>>> listar() {

        return ResponseEntity.ok(
                ApiResponse.<List<Orden>>builder()
                        .success(true)
                        .message("Listado obtenido")
                        .data(ordenService.listar())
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
    public ResponseEntity<ApiResponse<Orden>> obtener(
            @Parameter(description = "Identificador único del Producto (id)", example = "12345")
            @PathVariable Long id) {

        Orden orden = ordenService.obtener(id);

        return ResponseEntity.ok(
                ApiResponse.<Orden>builder()
                        .success(true)
                        .message("orden obtenido")
                        .data(orden)
                        .build()
        );
    }

    @Operation(
            summary = "Actualizar Orden por id",
            description = "Modifica los datos de un Orden existente. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orden actualizada con éxito"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Datos de actualización inválidos"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR','USER')")
    public ResponseEntity<ApiResponse<Orden>> actualizar(
            @Parameter(description = "Identificador único del Orden (id)", example = "12345")
            @PathVariable Long id,
            @Valid @RequestBody OrdenDTO dto) {

        Orden orden = ordenService.actualizar(id, dto);

        return ResponseEntity.ok(
                ApiResponse.<Orden>builder()
                        .success(true)
                        .message("orden actualizado")
                        .data(orden)
                        .build()
        );
    }

    @Operation(
            summary = "Eliminar Orden por id",
            description = "Elimina o deja sin efecto Orden del sistema. Requiere rol ADMIN."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Orden eliminado con éxito"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "No autenticado o token inválido"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Acceso denegado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Orden no encontrada")
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR','USER')")
    public ResponseEntity<ApiResponse<Void>> eliminar(
            @Parameter(description = "Identificador único del Orden (id)", example = "12345")
            @PathVariable Long id) {

        ordenService.eliminar(id);

        return ResponseEntity.status(200).body(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Orden eliminado")
                        .build()
        );
    }
}