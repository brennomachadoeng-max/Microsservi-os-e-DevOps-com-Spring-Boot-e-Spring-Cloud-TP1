package com.Pedido.Pedidos.pedido.dto;

import com.Pedido.Pedidos.pedido.model.StatusPedido;

import java.time.LocalDateTime;

public record PedidoResponse (
        Integer id,
        Integer clienteId,
        Integer idEndereco,
        LocalDateTime dataPedido,
        StatusPedido status
) {
}
