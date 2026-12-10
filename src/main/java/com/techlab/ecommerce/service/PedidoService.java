package com.techlab.ecommerce.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.techlab.ecommerce.dto.pedido.ItemPedidoRequest;
import com.techlab.ecommerce.dto.pedido.LineaPedidoResponse;
import com.techlab.ecommerce.dto.pedido.PedidoRequest;
import com.techlab.ecommerce.dto.pedido.PedidoResponse;
import com.techlab.ecommerce.entity.LineaPedido;
import com.techlab.ecommerce.entity.Pedido;
import com.techlab.ecommerce.entity.Producto;
import com.techlab.ecommerce.exception.PedidoNoEncontradoException;
import com.techlab.ecommerce.exception.ProductoNoEncontradoException;
import com.techlab.ecommerce.exception.StockInsuficienteException;
import com.techlab.ecommerce.repository.PedidoRepository;
import com.techlab.ecommerce.repository.ProductoRepository;

@Service
@Transactional(readOnly = true)
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
            ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional
    public PedidoResponse crear(PedidoRequest request) {
        Pedido pedido = new Pedido();
        pedido.setFecha(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;
        List<LineaPedido> lineas = new ArrayList<>();

        for (ItemPedidoRequest item : request.items()) {
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new ProductoNoEncontradoException(item.productoId()));

            if (producto.getStock() < item.cantidad()) {
                throw new StockInsuficienteException(
                        producto.getNombre(), producto.getStock(), item.cantidad());
            }

            // Descuenta stock (dirty checking de JPA lo persiste al final de la
            // transacción)
            producto.setStock(producto.getStock() - item.cantidad());

            LineaPedido linea = new LineaPedido();
            linea.setProducto(producto);
            linea.setCantidad(item.cantidad());
            linea.setPrecioUnitario(producto.getPrecio());
            pedido.addLinea(linea);
            lineas.add(linea);

            total = total.add(
                    producto.getPrecio().multiply(BigDecimal.valueOf(item.cantidad())));
        }

        pedido.setTotal(total);
        Pedido guardado = pedidoRepository.save(pedido);
        return toResponse(guardado);
    }

    public List<PedidoResponse> listar() {
        return pedidoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public PedidoResponse buscarPorId(int id) {
        Pedido pedido = pedidoRepository.findByIdWithLineas(id)
                .orElseThrow(() -> new PedidoNoEncontradoException(id));
        return toResponse(pedido);
    }

    private PedidoResponse toResponse(Pedido p) {
        List<LineaPedidoResponse> lineas = p.getLineas().stream()
                .map(l -> new LineaPedidoResponse(
                        l.getProducto().getId(),
                        l.getProducto().getNombre(),
                        l.getCantidad(),
                        l.getPrecioUnitario(),
                        l.getPrecioUnitario().multiply(BigDecimal.valueOf(l.getCantidad()))))
                .toList();

        return new PedidoResponse(p.getId(), p.getFecha(), p.getTotal(), lineas);
    }
}