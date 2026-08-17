package com.api.Gateway.pedidos.pedido.dto;


public record PedidoRequest(
        Integer clienteId,
        Integer idEndereco
) {
}
