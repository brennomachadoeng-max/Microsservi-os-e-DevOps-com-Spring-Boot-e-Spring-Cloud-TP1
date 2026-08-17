package com.Cliente.Clientes.cliente.service;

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

    public Cliente cadastrar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> buscar() {
        return clienteRepository.findAll();
    }

    public Cliente selecionar(Integer id) {
        return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public Cliente atualizar(Integer id, Cliente cliente) {
        Cliente clienteExistente = clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        clienteExistente.setNome(cliente.getNome());
        clienteExistente.setNumero(cliente.getNumero());
        return clienteRepository.save(clienteExistente);
    }
}
