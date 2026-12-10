package com.techlab.ecommerce.dto.producto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductoRequest(
        @NotBlank(message = "El nombre es obligatorio") String nombre,

        @NotNull(message = "El precio es obligatorio") @Positive(message = "El precio debe ser mayor a cero") BigDecimal precio,

        @PositiveOrZero(message = "El stock no puede ser negativo") int stock,

        @NotNull(message = "La categoría es obligatoria") Integer categoriaId) {
}