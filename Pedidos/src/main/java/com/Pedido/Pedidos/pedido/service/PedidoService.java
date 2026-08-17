package com.Pedido.Pedidos.pedido.service;

import com.Pedido.Pedidos.pedido.model.Pedido;
import com.Pedido.Pedidos.pedido.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // Cadastrar pedido
    public Pedido cadastrar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // Buscar todos os pedidos
    public List<Pedido> buscar() {
        return pedidoRepository.findAll();
    }

    // Selecionar pedido pelo ID
    public Pedido selecionar(Integer id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    // Atualizar pedido
    public Pedido atualizar(Integer id, Pedido pedido) {

        Pedido pedidoExistente = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedidoExistente.setClienteId(pedido.getClienteId());
        pedidoExistente.setIdEndereco(pedido.getIdEndereco());
        pedidoExistente.setDataPedido(pedido.getDataPedido());
        pedidoExistente.setStatus(pedido.getStatus());

        return pedidoRepository.save(pedidoExistente);
    }
}
