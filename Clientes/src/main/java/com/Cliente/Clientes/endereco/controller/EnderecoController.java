package com.Cliente.Clientes.endereco.controller;

import com.Cliente.Clientes.endereco.dto.EnderecoRequest;
import com.Cliente.Clientes.endereco.dto.EnderecoResponse;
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

    @PostMapping
    public ResponseEntity<EnderecoResponse> cadastrar(@RequestBody EnderecoRequest enderecoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enderecoService.cadastrar(enderecoRequest));
    }
    @GetMapping
    public ResponseEntity<List<EnderecoResponse>> buscar() {
        return ResponseEntity.status(HttpStatus.OK).body(enderecoService.buscar());
    }
    @GetMapping("/{id}")
    public ResponseEntity<EnderecoResponse> selecionar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(enderecoService.selecionar(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<EnderecoResponse> atualizar(@PathVariable Integer id, @RequestBody EnderecoRequest enderecoRequest ) {
        return ResponseEntity.status(HttpStatus.OK).body(enderecoService.atualizar(id, enderecoRequest));
    }
}