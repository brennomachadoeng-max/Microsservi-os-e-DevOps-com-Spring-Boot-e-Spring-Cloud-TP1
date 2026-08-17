package com.Pedido.Pedidos.pedido.repository;

import com.Pedido.Pedidos.pedido.model.Pedido;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PedidoRepository extends MongoRepository<Pedido, Integer> {
}
