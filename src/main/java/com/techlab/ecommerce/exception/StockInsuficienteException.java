package com.techlab.ecommerce.exception;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String producto, int disponible, int solicitado) {
        super(String.format(
                "Stock insuficiente para '%s': disponible=%d, solicitado=%d",
                producto, disponible, solicitado));
    }
}