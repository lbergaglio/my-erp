package com.myerp.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.myerp.domain.model.Client;

public interface ClientRepository {
    
    void save(Client client);

    Optional<Client> findById(UUID id);

    Optional<Client> findByCuitCuil(String cuitCuil);

    List<Client> findAll();
}
