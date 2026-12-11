package com.example.ms_orden.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdenDTO {


    @NotBlank(message = "La fecha es obligatorio") 
    private String fecha;

    @NotBlank(message =  "El nombre del cliente no puede estar vacio")
    private String nombreCliente;

    @NotBlank(message =  "El estado no puede estar vacio")
    private String estado;

    @NotNull(message = "El total no puede estar vacio")
    @Min(value = 0, message = "El total debe ser positivo")
    private Integer total;

}
