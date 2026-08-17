package com.api.Gateway.pedidos.pedido.controller;

import com.api.Gateway.pedidos.pedido.api.PedidoAPI;
import com.api.Gateway.pedidos.pedido.dto.PedidoRequest;
import com.api.Gateway.pedidos.pedido.dto.PedidoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoAPI pedidoAPI;

    public PedidoController(PedidoAPI pedidoAPI) {
        this.pedidoAPI = pedidoAPI;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> cadastrar(@RequestBody PedidoRequest pedidoRequest) {
        return pedidoAPI.cadastrar(pedidoRequest);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> buscar() {
        return pedidoAPI.buscar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> selecionar(@PathVariable Integer id) {
        return pedidoAPI.selecionar(id);
    }

    @PutMapping("/pedidoACaminho/{id}")
    public ResponseEntity<PedidoResponse> aCaminho(@PathVariable Integer id) {
        return pedidoAPI.aCaminho(id);
    }

    @PutMapping("/pedidoCancelado/{id}")
    public ResponseEntity<PedidoResponse> cancelado(@PathVariable Integer id) {
        return pedidoAPI.cancelado(id);
    }

    @PutMapping("/pedidoEntregue/{id}")
    public ResponseEntity<PedidoResponse> entregue(@PathVariable Integer id) {
        return pedidoAPI.entregue(id);
    }

}
