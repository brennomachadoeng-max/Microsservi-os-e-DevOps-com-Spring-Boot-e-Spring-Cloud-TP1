package com.Cliente.Clientes.endereco.controller;

import com.Cliente.Clientes.endereco.model.Endereco;
import com.Cliente.Clientes.endereco.service.EnderecoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    private final EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }

    // Cadastrar endereço
    @PostMapping
    public ResponseEntity<Endereco> cadastrar(@RequestBody Endereco endereco) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(enderecoService.cadastrar(endereco));
    }

    // Buscar todos os endereços
    @GetMapping
    public ResponseEntity<List<Endereco>> buscar() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(enderecoService.buscar());
    }

    // Buscar endereço pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Endereco> selecionar(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(enderecoService.selecionar(id));
    }

    // Atualizar endereço
    @PutMapping("/{id}")
    public ResponseEntity<Endereco> atualizar(
            @PathVariable Integer id,
            @RequestBody Endereco endereco) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(enderecoService.atualizar(id, endereco));
    }
}