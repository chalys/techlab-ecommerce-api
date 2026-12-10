package com.techlab.ecommerce.dto.categoria;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank(message = "El nombre es obligatorio") String nombre) {
}