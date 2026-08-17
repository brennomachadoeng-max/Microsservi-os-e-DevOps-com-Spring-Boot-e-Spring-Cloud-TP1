package com.Pedido.Pedidos.pedido.dto;


public record PedidoRequest(
        Integer clienteId,
        Integer idEndereco
) {
}
