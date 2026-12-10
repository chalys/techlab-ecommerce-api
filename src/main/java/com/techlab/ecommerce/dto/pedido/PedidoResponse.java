package com.techlab.ecommerce.dto.pedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
    int id,
    LocalDateTime fecha,
    BigDecimal total,
    List<LineaPedidoResponse> lineas
) {}
