package com.Pedido.Pedidos.itemPedido.repository;

import com.Pedido.Pedidos.itemPedido.model.ItemPedido;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ItemPedidoRepository extends MongoRepository<ItemPedido, Integer> {
    Optional<ItemPedido> findTopByOrderByIdDesc();

}
