package com.Pedido.Pedidos.itemPedido.controller;

import com.Pedido.Pedidos.itemPedido.dto.ItemPedidoRequest;
import com.Pedido.Pedidos.itemPedido.dto.ItemPedidoResponse;
import com.Pedido.Pedidos.itemPedido.model.ItemPedido;
import com.Pedido.Pedidos.itemPedido.service.ItemPedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itens-pedido")
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;

    public ItemPedidoController(ItemPedidoService itemPedidoService) {
        this.itemPedidoService = itemPedidoService;
    }

    @PostMapping
    public ResponseEntity<ItemPedidoResponse> cadastrar(@RequestBody ItemPedidoRequest itemPedidoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemPedidoService.cadastrar(itemPedidoRequest));
    }

    @GetMapping
    public ResponseEntity<List<ItemPedidoResponse>> buscar() {
        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.buscar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemPedidoResponse> selecionar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.selecionar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemPedidoResponse> atualizar(@PathVariable Integer id, @RequestBody ItemPedidoRequest itemPedidoRequest) {

        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.atualizarProduto(id, itemPedidoRequest));
    }

    @PatchMapping("/{id}/separado")
    public ResponseEntity<ItemPedidoResponse> alternarSeparacao(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.alternarSeparacao(id));
    }

    @PatchMapping("/{id}/item-para-compra")
    public ResponseEntity<ItemPedidoResponse> alternarItemParaCompra(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.alternarItemParaCompra(id));
    }
}
