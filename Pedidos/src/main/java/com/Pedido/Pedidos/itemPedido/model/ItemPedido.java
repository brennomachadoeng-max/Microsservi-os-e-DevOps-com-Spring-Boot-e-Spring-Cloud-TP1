package com.Pedido.Pedidos.itemPedido.model;

import lombok.Getter;
import lombok.NoArgsConstructor; // 1. Import do Lombok
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor // 2. Adicione esta anotação
@Document(collection = "itens_pedido")
public class ItemPedido {

    @Id
    private Integer id;

    private String produto;

    private Boolean separado = false;

    private Boolean itemParaCompra = false;

    private Integer pedidoId;

    public ItemPedido(Integer id, String produto, Integer pedidoId) {
        this.id = id;
        this.produto = produto;
        this.pedidoId = pedidoId;
    }

    public ItemPedido(Integer id, String produto, Boolean separado, Boolean itemParaCompra, Integer pedidoId) {
        this.id = id;
        this.produto = produto;
        this.separado = separado;
        this.itemParaCompra = itemParaCompra;
        this.pedidoId = pedidoId;
    }
}