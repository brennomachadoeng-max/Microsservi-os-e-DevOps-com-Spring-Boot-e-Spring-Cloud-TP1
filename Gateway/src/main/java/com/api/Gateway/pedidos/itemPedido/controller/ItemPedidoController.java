package com.api.Gateway.pedidos.itemPedido.controller;

import com.api.Gateway.pedidos.itemPedido.api.ItemPedidoAPI;
import com.api.Gateway.pedidos.itemPedido.dto.ItemPedidoRequest;
import com.api.Gateway.pedidos.itemPedido.dto.ItemPedidoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itens-pedido")
public class ItemPedidoController {

    private final ItemPedidoAPI itemPedidoAPI;

    public ItemPedidoController(ItemPedidoAPI itemPedidoAPI) {
        this.itemPedidoAPI = itemPedidoAPI;
    }

    @PostMapping
    public ResponseEntity<ItemPedidoResponse> cadastrar(@RequestBody ItemPedidoRequest itemPedidoRequest) {
        return itemPedidoAPI.cadastrar(itemPedidoRequest);
    }

    @GetMapping
    public ResponseEntity<List<ItemPedidoResponse>> buscar() {
        return itemPedidoAPI.buscar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemPedidoResponse> selecionar(@PathVariable Integer id) {
        return itemPedidoAPI.selecionar(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemPedidoResponse> atualizar(@PathVariable Integer id, @RequestBody ItemPedidoRequest itemPedidoRequest) {
        return itemPedidoAPI.atualizar(id, itemPedidoRequest);
    }

    @PatchMapping("/{id}/separado")
    public ResponseEntity<ItemPedidoResponse> alternarSeparacao(@PathVariable Integer id) {
        return itemPedidoAPI.alternarSeparacao(id);
    }

    @PatchMapping("/{id}/item-para-compra")
    public ResponseEntity<ItemPedidoResponse> alternarItemParaCompra(@PathVariable Integer id) {
        return itemPedidoAPI.alternarItemParaCompra(id);
    }
}
