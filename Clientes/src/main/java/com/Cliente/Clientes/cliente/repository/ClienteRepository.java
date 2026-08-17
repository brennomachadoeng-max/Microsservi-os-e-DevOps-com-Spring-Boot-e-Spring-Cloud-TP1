package com.Cliente.Clientes.cliente.repository;

import com.Cliente.Clientes.cliente.model.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ClienteRepository extends MongoRepository<Cliente,Integer> {
   Optional<Cliente> findTopByOrderByIdDesc();
}
