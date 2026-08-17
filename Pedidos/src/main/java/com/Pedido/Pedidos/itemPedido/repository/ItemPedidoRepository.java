package com.Pedido.Pedidos.itemPedido.repository;

import com.Pedido.Pedidos.itemPedido.model.ItemPedido;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ItemPedidoRepository extends MongoRepository<ItemPedido, Integer> {
}
