package com.agromarket.dto;

import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

@Data
public class ProductoRequest {
    @NotBlank
    private String nombre;

    private String descripcion;

    @DecimalMin("0.01")
    private BigDecimal precio;

    @Min(0)
    private Integer stock;
}
