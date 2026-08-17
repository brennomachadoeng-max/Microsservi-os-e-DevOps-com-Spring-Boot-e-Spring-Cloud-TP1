package com.Cliente.Clientes.endereco.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "enderecos")
public class Endereco {

    @Id
    private Integer id;

    private String rua;
    private Integer numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    private String complemento;

    private String clienteId;

    public Endereco(Integer id, String rua, Integer numero, String bairro, String cidade, String estado, String cep, String complemento, String clienteId) {
        this.id = id;
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.complemento = complemento;
        this.clienteId = clienteId;
    }
}