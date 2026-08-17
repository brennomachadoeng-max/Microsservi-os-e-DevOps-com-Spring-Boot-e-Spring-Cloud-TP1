package com.Pedido.Pedidos.itemPedido.service;

import com.Pedido.Pedidos.itemPedido.dto.ItemPedidoRequest;
import com.Pedido.Pedidos.itemPedido.dto.ItemPedidoResponse;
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

    public ItemPedidoResponse cadastrar(ItemPedidoRequest itemPedidoRequest) {
        Integer ultimoId = itemPedidoRepository.findTopByOrderByIdDesc().map(ItemPedido::getId).orElse(0);
        ItemPedido itemPedido = new ItemPedido(++ultimoId, itemPedidoRequest.produto(), itemPedidoRequest.pedidoId());
        return itemPedidoParaItemPedidoResponse(itemPedidoRepository.save(itemPedido));
    }
    public List<ItemPedidoResponse> buscar() {
        return itemPedidoRepository.findAll().stream().map(this::itemPedidoParaItemPedidoResponse).toList();
    }
    public ItemPedidoResponse selecionar(Integer id) {
        return itemPedidoParaItemPedidoResponse(itemPedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Item do pedido não encontrado")));
    }
    public ItemPedidoResponse atualizarProduto(Integer id, ItemPedidoRequest itemPedidoRequest) {
        ItemPedido itemExistente = itemPedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Item do pedido não encontrado"));
        itemExistente.setProduto(itemPedidoRequest.produto());
        return itemPedidoParaItemPedidoResponse(itemPedidoRepository.save(itemExistente));
    }
    public ItemPedidoResponse alternarSeparacao(Integer id) {
        ItemPedido item = itemPedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Item do pedido não encontrado"));
        item.setSeparado(!item.getSeparado());
        return itemPedidoParaItemPedidoResponse(itemPedidoRepository.save(item));
    }
    public ItemPedidoResponse alternarItemParaCompra(Integer id) {
        ItemPedido item = itemPedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Item do pedido não encontrado"));
        item.setItemParaCompra(!item.getItemParaCompra());
        return itemPedidoParaItemPedidoResponse(itemPedidoRepository.save(item));
    }

    public ItemPedidoResponse itemPedidoParaItemPedidoResponse(ItemPedido pedido) {
        return new ItemPedidoResponse(pedido.getId(), pedido.getProduto(), pedido.getSeparado(), pedido.getItemParaCompra(), pedido.getPedidoId());
    }
}
