package com.api.Gateway.clientes.endereco.api;

import com.api.Gateway.clientes.endereco.dto.EnderecoRequest;
import com.api.Gateway.clientes.endereco.dto.EnderecoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "Clientes",
        contextId = "enderecoAPI")
public interface EnderecoAPI {

    @PostMapping("/enderecos")
    ResponseEntity<EnderecoResponse> cadastrar(@RequestBody EnderecoRequest enderecoRequest);

    @GetMapping("/enderecos")
    ResponseEntity<List<EnderecoResponse>> buscar();

    @GetMapping("/enderecos/{id}")
    ResponseEntity<EnderecoResponse> selecionar(@PathVariable Integer id);

    @PutMapping("/enderecos/{id}")
    ResponseEntity<EnderecoResponse> atualizar(@PathVariable Integer id, @RequestBody EnderecoRequest enderecoRequest);
}

