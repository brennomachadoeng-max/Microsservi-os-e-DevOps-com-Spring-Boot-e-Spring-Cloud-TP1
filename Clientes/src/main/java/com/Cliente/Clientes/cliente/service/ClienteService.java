package com.Cliente.Clientes.cliente.service;

import com.Cliente.Clientes.cliente.dto.ClienteRequest;
import com.Cliente.Clientes.cliente.dto.ClienteResponse;
import com.Cliente.Clientes.cliente.model.Cliente;
import com.Cliente.Clientes.cliente.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public ClienteResponse cadastrar(ClienteRequest clienteRequest) {
        Integer ultimoId = clienteRepository.findTopByOrderByIdDesc().map(Cliente::getId).orElse(0);
        Cliente cliente = new Cliente(++ultimoId, clienteRequest.nome(), clienteRequest.numero());
        return clienteParaClienteResponse(clienteRepository.save(cliente));
    }

    public List<ClienteResponse> buscar() {
        return clienteRepository.findAll().stream().map(this::clienteParaClienteResponse).toList();
    }

    public ClienteResponse selecionar(Integer id) {
        return clienteParaClienteResponse(clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado")));
    }

    public ClienteResponse atualizar(Integer id, ClienteRequest clienteRequest) {
        Cliente clienteExistente = clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        clienteExistente.setNome(clienteRequest.nome());
        clienteExistente.setNumero(clienteRequest.numero());
        return clienteParaClienteResponse(clienteRepository.save(clienteExistente));
    }

    public ClienteResponse clienteParaClienteResponse(Cliente cliente) {
        return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getNumero());
    }
}
