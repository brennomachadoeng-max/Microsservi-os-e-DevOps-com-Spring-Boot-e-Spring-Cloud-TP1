package com.api.Gateway.pedidos.itemPedido.dto;

public record ItemPedidoResponse(
        Integer id,
        String produto,
        Boolean separado,
        Boolean itemParaCompra,
        Integer pedidoId
) {
}
