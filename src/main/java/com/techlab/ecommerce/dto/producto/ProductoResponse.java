package com.techlab.ecommerce.dto.producto;

import java.math.BigDecimal;

public record ProductoResponse(
        int id,
        String nombre,
        BigDecimal precio,
        int stock,
        String categoria) {
}
