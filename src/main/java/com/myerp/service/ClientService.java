package com.myerp.service;

import java.util.List;
import java.util.UUID;

import com.myerp.domain.exception.DuplicatedDataException;
import com.myerp.domain.exception.NotValidDataException;
import com.myerp.domain.model.Client;
import com.myerp.repository.ClientRepository;

public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client createClient(String name, String cuitCuil, String email) {
        validateClientData(name, cuitCuil, email);
        checkDuplicateCuitCuil(cuitCuil);

        //Reglas de negocio:
        //1. No puede existir otro cliente con el mismo cuitCuil
        if(clientRepository.findByCuitCuil(cuitCuil).isPresent()){
            throw new DuplicatedDataException("Ya existe un cliente con el mismo cuitCuil: " + cuitCuil);
        }

        Client client = new Client(UUID.randomUUID(), name.trim(), normalizeCuitCuil(cuitCuil), email.trim());
        clientRepository.save(client);
        return client;
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Client getClientById(UUID clientId) {
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new NotValidDataException("No se encontró un cliente con el ID: " + clientId));
    }

    public Client findClientByCuitCuil(String cuitCuil) {
        return clientRepository.findByCuitCuil(cuitCuil)
                .orElseThrow(() -> new NotValidDataException("No se encontró un cliente con el CUIT/CUIL: " + cuitCuil));
    }

    // Validaciones
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new NotValidDataException("El nombre del cliente no puede estar vacío");
        }
    }

    private void checkDuplicateCuitCuil(String cuitCuil) {
        if (clientRepository.findByCuitCuil(cuitCuil).isPresent()) {
            throw new DuplicatedDataException("Ya existe un cliente con el mismo CUIT/CUIL: " + cuitCuil);
        }

        String clean = normalizeCuitCuil(cuitCuil);

        //Permitir que el CUIT/CUIL se ingrese con o sin guiones, espacios o puntos, pero siempre se almacena sin esos caracteres.
        if(!clean.matches("\\d{11}")){
            throw new NotValidDataException("El CUIT/CUIL debe contener exactamente 11 dígitos: " + cuitCuil);
        }        
    }

    private String normalizeCuitCuil(String cuitCuil){
        return cuitCuil.trim().replace("-","").replace(" ","").replace(".","");
    }

    private String validateEmail(String email) {
        // Validar formato de email (muy básico)
        if (!email.contains("@") || !email.contains(".")) {
            throw new NotValidDataException("El email no tiene un formato válido: " + email);
        }
        return email.trim();
    }

    private void validateClientData(String name, String cuitCuil, String email) {
        validateName(name);
        checkDuplicateCuitCuil(cuitCuil);
        validateEmail(email);
    }

}