package com.Cliente.Clientes.endereco.service;

import com.Cliente.Clientes.endereco.dto.EnderecoRequest;
import com.Cliente.Clientes.endereco.dto.EnderecoResponse;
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

    public EnderecoResponse cadastrar(EnderecoRequest enderecoRequest) {
        Integer ultimoId = enderecoRepository.findTopByOrderByIdDesc().map(Endereco::getId).orElse(0);
        Endereco endereco = new Endereco(++ultimoId, enderecoRequest.rua(), enderecoRequest.numero(), enderecoRequest.bairro(), enderecoRequest.cidade(), enderecoRequest.estado(), enderecoRequest.cep(), enderecoRequest.complemento(), enderecoRequest.clienteId());
        return enderecoParaEnderecoResponse(enderecoRepository.save(endereco));
    }

    public List<EnderecoResponse> buscar() {
        return enderecoRepository.findAll().stream().map(this::enderecoParaEnderecoResponse).toList();
    }

    public EnderecoResponse selecionar(Integer id) {
        return enderecoParaEnderecoResponse(enderecoRepository.findById(id).orElseThrow(() -> new RuntimeException("Endereço não encontrado")));
    }

    public EnderecoResponse atualizar(Integer id, EnderecoRequest enderecoRequest) {
        Endereco enderecoExistente = enderecoRepository.findById(id).orElseThrow(() -> new RuntimeException("Endereço não encontrado"));
        enderecoExistente = enderecoRequestAtualizarEndereco(enderecoRequest,enderecoExistente);
        return enderecoParaEnderecoResponse(enderecoRepository.save(enderecoExistente));
    }

    public EnderecoResponse enderecoParaEnderecoResponse(Endereco endereco) {
        return new EnderecoResponse(endereco.getId(), endereco.getRua(), endereco.getNumero(), endereco.getBairro(), endereco.getCidade(), endereco.getEstado(), endereco.getCep(), endereco.getComplemento(), endereco.getClienteId());
    }
    public Endereco enderecoRequestAtualizarEndereco(EnderecoRequest enderecoRequest, Endereco endereco) {
        endereco.setRua(enderecoRequest.rua());
        endereco.setNumero(enderecoRequest.numero());
        endereco.setBairro(enderecoRequest.bairro());
        endereco.setCidade(enderecoRequest.cidade());
        endereco.setEstado(enderecoRequest.estado());
        endereco.setCep(enderecoRequest.cep());
        endereco.setComplemento(enderecoRequest.complemento());
        endereco.setClienteId(enderecoRequest.clienteId());
        return endereco;
    }
}