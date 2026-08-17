package com.api.Gateway.pedidos.itemPedido.dto;


public record ItemPedidoRequest(
        String produto,
        Integer pedidoId
) {
}
