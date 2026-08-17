package com.api.Gateway.clientes.cliente.controller;

import com.api.Gateway.clientes.cliente.api.ClienteAPI;
import com.api.Gateway.clientes.cliente.dto.ClienteRequest;
import com.api.Gateway.clientes.cliente.dto.ClienteResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteAPI clienteAPI;

    public ClienteController(ClienteAPI clienteAPI) {
        this.clienteAPI = clienteAPI;
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> cadastrar(@RequestBody ClienteRequest clienteRequest) {
        return clienteAPI.cadastrar(clienteRequest);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> buscar() {
        return clienteAPI.buscar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> selecionar(@PathVariable Integer id) {
        return clienteAPI.selecionar(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> atualizar(@PathVariable Integer id, @RequestBody ClienteRequest clienteRequest) {
        return clienteAPI.atualizar(id, clienteRequest);
    }
}
