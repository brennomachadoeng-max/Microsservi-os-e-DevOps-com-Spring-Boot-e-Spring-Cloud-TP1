package com.Cliente.Clientes.cliente.repository;

import com.Cliente.Clientes.cliente.model.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClienteRepository extends MongoRepository<Cliente,Integer> {
}
