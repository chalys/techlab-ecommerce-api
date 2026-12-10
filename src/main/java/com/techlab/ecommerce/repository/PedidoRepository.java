package com.techlab.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.techlab.ecommerce.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    @Query("SELECT DISTINCT p FROM Pedido p " +
            "JOIN FETCH p.lineas l " +
            "JOIN FETCH l.producto " +
            "WHERE p.id = :id")
    Optional<Pedido> findByIdWithLineas(@Param("id") int id);
}