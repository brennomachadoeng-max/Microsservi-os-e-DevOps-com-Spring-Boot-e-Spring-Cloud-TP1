package com.api.Gateway.clientes.endereco.dto;


public record EnderecoRequest(
        String rua,
        Integer numero,
        String bairro,
        String cidade,
        String estado,
        String cep,
        String complemento,
        String clienteId
) {
}
