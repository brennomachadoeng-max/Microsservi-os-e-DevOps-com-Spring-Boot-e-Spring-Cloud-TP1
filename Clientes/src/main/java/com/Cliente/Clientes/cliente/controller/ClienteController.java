package com.Cliente.Clientes.cliente.controller;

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
    public ResponseEntity<Cliente> cadastrar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.cadastrar(cliente));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> buscar() {
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.buscar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> selecionar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(clienteService.selecionar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable Integer id, @RequestBody Cliente cliente) {

        return ResponseEntity.status(HttpStatus.OK).body(clienteService.atualizar(id, cliente));
    }
}
