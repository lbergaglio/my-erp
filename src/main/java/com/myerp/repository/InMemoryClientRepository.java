package com.myerp.repository;

import java.util.*;

import com.myerp.domain.model.Client;

public class InMemoryClientRepository implements ClientRepository {
    private final Map<UUID, Client> clientsById = new HashMap<>();
    private final Map<String, Client> clientsByCuitCuil = new HashMap<>();

    @Override
    public void save(Client client) {
        clientsById.put(client.getId(), client);
        clientsByCuitCuil.put(normalizeCuitCuil(client.getCuitCuil()), client);
    }

    @Override
    public Optional<Client> findById(UUID id) {
        return Optional.ofNullable(clientsById.get(id));
    }

    @Override
    public Optional<Client> findByCuitCuil(String cuitCuil) {
        String key = normalizeCuitCuil(cuitCuil);
        return Optional.ofNullable(clientsByCuitCuil.get(key));
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(clientsById.values());
    }

    private String normalizeCuitCuil(String cuitCuil) {
        return cuitCuil == null ? "" : cuitCuil.trim().replace("-", "");
    }
}