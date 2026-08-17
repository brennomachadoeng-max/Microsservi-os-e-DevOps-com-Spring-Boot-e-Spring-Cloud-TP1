package com.api.Gateway.pedidos.pedido.api;

import com.api.Gateway.pedidos.itemPedido.dto.ItemPedidoResponse;
import com.api.Gateway.pedidos.pedido.dto.PedidoRequest;
import com.api.Gateway.pedidos.pedido.dto.PedidoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "Pedidos",
        contextId = "pedidoAPI")
public interface PedidoAPI {

    @PostMapping("/pedidos")
    ResponseEntity<PedidoResponse> cadastrar(@RequestBody PedidoRequest pedidoRequest);

    @GetMapping("/pedidos")
    ResponseEntity<List<PedidoResponse>> buscar();

    @GetMapping("/pedidos/{id}")
    ResponseEntity<PedidoResponse> selecionar(@PathVariable Integer id);

    @PutMapping("/pedidos/pedidoACaminho/{id}")
    ResponseEntity<PedidoResponse> aCaminho(@PathVariable Integer id);

    @PutMapping("/pedidos/pedidoCancelado/{id}")
    ResponseEntity<PedidoResponse> cancelado(@PathVariable Integer id);

    @PutMapping("/pedidoEntregue/{id}")
    ResponseEntity<PedidoResponse> entregue(@PathVariable Integer id);

}

