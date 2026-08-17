package com.Cliente.Clientes.cliente.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "cliente")
public class Cliente {

    @Id
    private Integer id;

    private String nome;
    private String numero;

    public Cliente(Integer id, String nome, String numero) {
        this.id = id;
        this.nome = nome;
        this.numero = numero;
    }
}
