package com.api.Gateway.clientes.cliente.api;

import com.api.Gateway.clientes.cliente.dto.ClienteRequest;
import com.api.Gateway.clientes.cliente.dto.ClienteResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "Clientes",
        contextId = "clienteAPI")
public interface ClienteAPI {

    @PostMapping("/clientes")
    ResponseEntity<ClienteResponse> cadastrar(@RequestBody ClienteRequest clienteRequest);

    @GetMapping("/clientes")
    ResponseEntity<List<ClienteResponse>> buscar();

    @GetMapping("/clientes/{id}")
    ResponseEntity<ClienteResponse> selecionar(@PathVariable Integer id);

    @PutMapping("/clientes/{id}")
    ResponseEntity<ClienteResponse> atualizar(@PathVariable Integer id, @RequestBody ClienteRequest clienteRequest);
}
