package com.techlab.ecommerce.dto.pedido;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemPedidoRequest(
        @NotNull(message = "El ID del producto es obligatorio") Integer productoId,

        @Min(value = 1, message = "La cantidad mínima es 1") int cantidad) {
}