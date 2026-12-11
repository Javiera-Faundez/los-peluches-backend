package com.example.ms_productos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductosDTO {
    

    @NotBlank(message =  "El nombre no puede estar vacio")
    private String nombre;

    @NotNull(message = "La cantidad no puede estar vacio")
    @Min(value = 0, message = "La cantidad debe ser positiva")
    private Integer cantidad;

    @NotBlank(message = "La categoria es obligatorio") 
    private String categoria;

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 0, message = "El precio debe ser positivo")
    private Integer precio;

    @NotBlank(message =  "El detalle no puede estar vacio")
    private String detalle;
}
