package com.Cliente.Clientes.cliente.controller;

import com.Cliente.Clientes.cliente.dto.ClienteRequest;
import com.Cliente.Clientes.cliente.dto.ClienteResponse;
import com.Cliente.Clientes.cliente.model.Cliente;
import com.Cliente.Clientes.cliente.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> cadastrar(@RequestBody ClienteRequest clienteRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.cadastrar(clienteRequest));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> buscar() {
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.buscar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> selecionar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.selecionar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> atualizar(@PathVariable Integer id, @RequestBody ClienteRequest clienteRequest) {

        return ResponseEntity.status(HttpStatus.OK).body(clienteService.atualizar(id, clienteRequest));
    }
}
