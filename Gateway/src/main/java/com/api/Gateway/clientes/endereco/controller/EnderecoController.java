package com.api.Gateway.clientes.endereco.controller;

import com.api.Gateway.clientes.endereco.api.EnderecoAPI;
import com.api.Gateway.clientes.endereco.dto.EnderecoRequest;
import com.api.Gateway.clientes.endereco.dto.EnderecoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    private final EnderecoAPI enderecoAPI;

    public EnderecoController(EnderecoAPI enderecoAPI) {
        this.enderecoAPI = enderecoAPI;
    }

    @PostMapping
    public ResponseEntity<EnderecoResponse> cadastrar(@RequestBody EnderecoRequest enderecoRequest) {
        return enderecoAPI.cadastrar(enderecoRequest);
    }

    @GetMapping
    public ResponseEntity<List<EnderecoResponse>> buscar() {
        return enderecoAPI.buscar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnderecoResponse> selecionar(@PathVariable Integer id) {
        return enderecoAPI.selecionar(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnderecoResponse> atualizar(@PathVariable Integer id, @RequestBody EnderecoRequest enderecoRequest) {
        return enderecoAPI.atualizar(id, enderecoRequest);
    }
}
