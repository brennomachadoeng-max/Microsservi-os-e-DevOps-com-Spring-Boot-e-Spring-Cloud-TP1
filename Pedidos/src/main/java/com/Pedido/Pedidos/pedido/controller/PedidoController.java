package com.Pedido.Pedidos.pedido.controller;

import com.Pedido.Pedidos.pedido.dto.PedidoRequest;
import com.Pedido.Pedidos.pedido.dto.PedidoResponse;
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

    @PostMapping
    public ResponseEntity<PedidoResponse> cadastrar(@RequestBody PedidoRequest pedidoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.cadastrar(pedidoRequest));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> buscar() {
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.buscar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> selecionar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.selecionar(id));
    }


    @PutMapping("/pedidoACaminho/{id}")
    public ResponseEntity<PedidoResponse> aCaminho(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.pedidoACaminho(id));
    }

    @PutMapping("/pedidoCancelado/{id}")
    public ResponseEntity<PedidoResponse> cancelado(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.pedidoCancelado(id));
    }

    @PutMapping("/pedidoEntregue/{id}")
    public ResponseEntity<PedidoResponse> entregue(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(pedidoService.pedidoEntregue(id));
    }

}
