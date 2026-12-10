package com.techlab.ecommerce.exception;

public class PedidoNoEncontradoException extends RuntimeException {
    public PedidoNoEncontradoException(int id) {
        super("Pedido no encontrado con ID: " + id);
    }
}
