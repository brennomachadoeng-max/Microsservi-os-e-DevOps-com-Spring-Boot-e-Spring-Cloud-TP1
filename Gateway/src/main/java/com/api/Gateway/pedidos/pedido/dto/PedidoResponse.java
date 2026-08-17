package com.api.Gateway.pedidos.pedido.dto;

import java.time.LocalDateTime;

public record PedidoResponse (
        Integer id,
        Integer clienteId,
        Integer idEndereco,
        LocalDateTime dataPedido,
        StatusPedido status
) {
}
