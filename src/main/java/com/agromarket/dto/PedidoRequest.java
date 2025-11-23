package com.agromarket.dto;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class PedidoRequest {
    @NotNull
    private List<LineaPedido> items;

    @Data
    public static class LineaPedido {
        @NotNull
        private Long productoId;

        @Min(1)
        private Integer cantidad;
    }
}
