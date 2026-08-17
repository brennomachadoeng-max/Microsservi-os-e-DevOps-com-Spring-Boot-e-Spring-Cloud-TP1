package com.api.Gateway.pedidos.itemPedido.api;

import com.api.Gateway.pedidos.itemPedido.dto.ItemPedidoRequest;
import com.api.Gateway.pedidos.itemPedido.dto.ItemPedidoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "Pedidos",
        contextId = "itemPedidoAPI")
public interface ItemPedidoAPI {

    @PostMapping("/itens-pedido")
    ResponseEntity<ItemPedidoResponse> cadastrar(@RequestBody ItemPedidoRequest itemPedidoRequest);

    @GetMapping("/itens-pedido")
    ResponseEntity<List<ItemPedidoResponse>> buscar();

    @GetMapping("/itens-pedido/{id}")
    ResponseEntity<ItemPedidoResponse> selecionar(@PathVariable Integer id);

    @PutMapping("/itens-pedido/{id}")
    ResponseEntity<ItemPedidoResponse> atualizar(@PathVariable Integer id, @RequestBody ItemPedidoRequest itemPedidoRequest);

    @PatchMapping("/itens-pedido/{id}/separado")
    ResponseEntity<ItemPedidoResponse> alternarSeparacao(@PathVariable Integer id);

    @PatchMapping("/itens-pedido/{id}/item-para-compra")
    ResponseEntity<ItemPedidoResponse> alternarItemParaCompra(@PathVariable Integer id);

}

