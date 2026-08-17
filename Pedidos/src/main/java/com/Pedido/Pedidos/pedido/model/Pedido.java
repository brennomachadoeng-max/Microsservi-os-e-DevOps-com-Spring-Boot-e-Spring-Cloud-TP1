

package com.Pedido.Pedidos.pedido.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "pedidos")
public class Pedido {

    @Id
    private Integer id;

    private Integer clienteId;

    private Integer idEndereco;

    private LocalDateTime dataPedido;

    private StatusPedido status;
}
