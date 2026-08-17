package com.Pedido.Pedidos.pedido.repository;

import com.Pedido.Pedidos.pedido.model.Pedido;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PedidoRepository extends MongoRepository<Pedido, Integer> {
    Optional<Pedido> findTopByOrderByIdDesc();
}
