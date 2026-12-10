package com.techlab.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.techlab.ecommerce.dto.producto.ProductoRequest;
import com.techlab.ecommerce.dto.producto.ProductoResponse;
import com.techlab.ecommerce.entity.Categoria;
import com.techlab.ecommerce.entity.Producto;
import com.techlab.ecommerce.exception.ProductoDuplicadoException;
import com.techlab.ecommerce.exception.ProductoNoEncontradoException;
import com.techlab.ecommerce.repository.CategoriaRepository;
import com.techlab.ecommerce.repository.ProductoRepository;

@Service
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository,
            CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {
        if (productoRepository.existsByNombreIgnoreCase(request.nombre())) {
            throw new ProductoDuplicadoException(request.nombre());
        }
        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new ProductoNoEncontradoException(request.categoriaId()));

        Producto producto = new Producto(
                request.nombre(),
                request.precio(),
                request.stock(),
                categoria);
        Producto guardado = productoRepository.save(producto);
        return toResponse(guardado);
    }

    public List<ProductoResponse> listar() {
        return productoRepository.findAllWithCategoria().stream()
                .map(this::toResponse)
                .toList();
    }

    public ProductoResponse buscarPorId(int id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException(id));
        return toResponse(producto);
    }

    @Transactional
    public void eliminar(int id) {
        if (!productoRepository.existsById(id)) {
            throw new ProductoNoEncontradoException(id);
        }
        productoRepository.deleteById(id);
    }

    private ProductoResponse toResponse(Producto p) {
        return new ProductoResponse(
                p.getId(),
                p.getNombre(),
                p.getPrecio(),
                p.getStock(),
                p.getCategoria() != null ? p.getCategoria().getNombre() : null);
    }
}