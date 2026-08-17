package com.Pedido.Pedidos.itemPedido.dto;

import com.Pedido.Pedidos.pedido.model.StatusPedido;

import java.time.LocalDateTime;

public record ItemPedidoResponse(
        Integer id,
        String produto,
        Boolean separado,
        Boolean itemParaCompra,
        Integer pedidoId
) {
}
