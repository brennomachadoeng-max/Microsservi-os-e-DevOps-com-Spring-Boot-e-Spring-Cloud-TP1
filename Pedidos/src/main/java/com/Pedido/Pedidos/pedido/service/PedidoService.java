package com.Pedido.Pedidos.pedido.service;

import com.Pedido.Pedidos.pedido.dto.PedidoRequest;
import com.Pedido.Pedidos.pedido.dto.PedidoResponse;
import com.Pedido.Pedidos.pedido.model.Pedido;
import com.Pedido.Pedidos.pedido.model.StatusPedido;
import com.Pedido.Pedidos.pedido.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public PedidoResponse cadastrar(PedidoRequest pedidoRequest) {
        Integer ultimoId = pedidoRepository.findTopByOrderByIdDesc().map(Pedido::getId).orElse(0);
        Pedido pedido = new Pedido(++ultimoId, pedidoRequest.clienteId(), pedidoRequest.idEndereco(), LocalDateTime.now(), StatusPedido.EM_PREPARACAO);
        return pedidoParaPedidoResponse(pedidoRepository.save(pedido));
    }

    public List<PedidoResponse> buscar() {
        return pedidoRepository.findAll().stream().map(this::pedidoParaPedidoResponse).toList();
    }
    public PedidoResponse selecionar(Integer id) {
        return pedidoParaPedidoResponse(pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado")));
    }

    public PedidoResponse pedidoACaminho(Integer id) {
        Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus(StatusPedido.A_CAMINHO);
        return pedidoParaPedidoResponse(pedidoRepository.save(pedido));
    }
    public PedidoResponse pedidoEntregue(Integer id) {
        Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus(StatusPedido.ENTREGUE);
        return pedidoParaPedidoResponse(pedidoRepository.save(pedido));
    }
    public PedidoResponse pedidoCancelado(Integer id) {
        Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus(StatusPedido.CANCELADO);
        return pedidoParaPedidoResponse(pedidoRepository.save(pedido));
    }

    public PedidoResponse pedidoParaPedidoResponse(Pedido pedido) {
        return new PedidoResponse(pedido.getId(), pedido.getClienteId(), pedido.getIdEndereco(), pedido.getDataPedido(), pedido.getStatus());
    }
}
