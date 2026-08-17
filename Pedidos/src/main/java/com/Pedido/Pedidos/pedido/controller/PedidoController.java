package com.Pedido.Pedidos.pedido.controller;

import com.Pedido.Pedidos.pedido.model.Pedido;
import com.Pedido.Pedidos.pedido.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Cadastrar pedido
    @PostMapping
    public ResponseEntity<Pedido> cadastrar(@RequestBody Pedido pedido) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.cadastrar(pedido));
    }

    // Buscar todos os pedidos
    @GetMapping
    public ResponseEntity<List<Pedido>> buscar() {
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.buscar());
    }

    // Selecionar pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> selecionar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.selecionar(id));
    }

    // Atualizar pedido
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> atualizar(
            @PathVariable Integer id,
            @RequestBody Pedido pedido) {

        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.atualizar(id, pedido));
    }
}
