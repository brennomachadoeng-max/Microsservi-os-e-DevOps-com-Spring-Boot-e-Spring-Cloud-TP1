package com.Cliente.Clientes.endereco.service;

import com.Cliente.Clientes.endereco.model.Endereco;
import com.Cliente.Clientes.endereco.repository.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;

    public EnderecoService(EnderecoRepository enderecoRepository) {
        this.enderecoRepository = enderecoRepository;
    }

    // Cadastrar endereço
    public Endereco cadastrar(Endereco endereco) {
        return enderecoRepository.save(endereco);
    }

    // Buscar todos os endereços
    public List<Endereco> buscar() {
        return enderecoRepository.findAll();
    }

    // Selecionar endereço pelo ID
    public Endereco selecionar(Integer id) {
        return enderecoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Endereço não encontrado"));
    }

    // Atualizar endereço
    public Endereco atualizar(Integer id, Endereco endereco) {

        Endereco enderecoExistente = enderecoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Endereço não encontrado"));

        enderecoExistente.setRua(endereco.getRua());
        enderecoExistente.setNumero(endereco.getNumero());
        enderecoExistente.setBairro(endereco.getBairro());
        enderecoExistente.setCidade(endereco.getCidade());
        enderecoExistente.setEstado(endereco.getEstado());
        enderecoExistente.setCep(endereco.getCep());
        enderecoExistente.setComplemento(endereco.getComplemento());
        enderecoExistente.setClienteId(endereco.getClienteId());

        return enderecoRepository.save(enderecoExistente);
    }
}