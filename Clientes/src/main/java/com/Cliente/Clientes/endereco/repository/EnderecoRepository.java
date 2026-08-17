package com.Cliente.Clientes.endereco.repository;

import com.Cliente.Clientes.endereco.model.Endereco;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface EnderecoRepository extends MongoRepository<Endereco,Integer> {
    Optional<Endereco> findTopByOrderByIdDesc();

}
