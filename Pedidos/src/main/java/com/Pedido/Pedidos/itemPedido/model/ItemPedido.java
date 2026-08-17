package com.Pedido.Pedidos.itemPedido.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "itens_pedido")
public class ItemPedido {

    @Id
    private Integer id;

    private String produto;

    private Boolean separado = false;

    private Boolean itemParaCompra = false;

    private Integer pedidoId;
}