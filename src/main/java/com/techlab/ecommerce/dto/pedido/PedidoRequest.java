package com.techlab.ecommerce.dto.pedido;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public record PedidoRequest(
        @NotEmpty(message = "El pedido debe tener al menos un ítem") List<@Valid ItemPedidoRequest> items) {
}