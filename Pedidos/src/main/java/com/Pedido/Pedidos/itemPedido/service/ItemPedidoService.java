package com.Pedido.Pedidos.itemPedido.service;

import com.Pedido.Pedidos.itemPedido.model.ItemPedido;
import com.Pedido.Pedidos.itemPedido.repository.ItemPedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;

    public ItemPedidoService(ItemPedidoRepository itemPedidoRepository) {
        this.itemPedidoRepository = itemPedidoRepository;
    }

    public ItemPedido cadastrar(ItemPedido itemPedido) {
        return itemPedidoRepository.save(itemPedido);
    }

    public List<ItemPedido> buscar() {
        return itemPedidoRepository.findAll();
    }

    public ItemPedido selecionar(Integer id) {
        return itemPedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item do pedido não encontrado"));
    }

    public ItemPedido atualizar(Integer id, ItemPedido itemPedido) {

        ItemPedido itemExistente = itemPedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item do pedido não encontrado"));

        itemExistente.setProduto(itemPedido.getProduto());
        itemExistente.setSeparado(itemPedido.getSeparado());
        itemExistente.setItemParaCompra(itemPedido.getItemParaCompra());

        return itemPedidoRepository.save(itemExistente);
    }

    public ItemPedido alternarSeparacao(Integer id) {
        ItemPedido item = itemPedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Item do pedido não encontrado"));
        item.setSeparado(!item.getSeparado());
        return itemPedidoRepository.save(item);
    }

    public ItemPedido alternarItemParaCompra(Integer id) {
        ItemPedido item = itemPedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Item do pedido não encontrado"));
        item.setItemParaCompra(!item.getItemParaCompra());
        return itemPedidoRepository.save(item);
    }
}
