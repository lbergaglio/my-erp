package com.myerp;

import java.util.Scanner;

import com.myerp.repository.ClientRepository;
import com.myerp.repository.InMemoryClientRepository;
import com.myerp.service.ClientService;
import com.myerp.ui.ClientMenu;

public class Main {
    public static void main(String[] args) {
        ClientRepository clientRepository = new InMemoryClientRepository();
        ClientService clientService = new ClientService(clientRepository);

        try (Scanner scanner = new Scanner(System.in)) {
            ClientMenu clientMenu = new ClientMenu(clientService, scanner);
            clientMenu.start();
        }
    }
}