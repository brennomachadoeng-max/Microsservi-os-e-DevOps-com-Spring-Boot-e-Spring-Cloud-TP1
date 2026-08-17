package com.Pedido.Pedidos.itemPedido.controller;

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
    public ResponseEntity<ItemPedido> cadastrar(@RequestBody ItemPedido itemPedido) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemPedidoService.cadastrar(itemPedido));
    }
    @GetMapping
    public ResponseEntity<List<ItemPedido>> buscar() {
        return ResponseEntity.status(HttpStatus.FOUND).body(itemPedidoService.buscar());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ItemPedido> selecionar(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.selecionar(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ItemPedido> atualizar(
            @PathVariable Integer id,
            @RequestBody ItemPedido itemPedido) {

        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.atualizar(id, itemPedido));
    }
    @PatchMapping("/{id}/separado")
    public ResponseEntity<ItemPedido> alternarSeparacao(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.alternarSeparacao(id));
    }
    @PatchMapping("/{id}/item-para-compra")
    public ResponseEntity<ItemPedido> alternarItemParaCompra(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(itemPedidoService.alternarItemParaCompra(id));
    }
}
