package com.techlab.ecommerce.dto.pedido;

import java.math.BigDecimal;

public record LineaPedidoResponse(
        int productoId,
        String productoNombre,
        int cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal) {
}