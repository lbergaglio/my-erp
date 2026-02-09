package com.myerp.ui;

import java.util.List;
import java.util.Scanner;

import com.myerp.domain.model.Client;
import com.myerp.service.ClientService;

public class ClientMenu {
    private final ClientService clientService;
    private final Scanner scanner;

    public ClientMenu(ClientService clientService, Scanner scanner) {
        this.clientService = clientService;
        this.scanner = scanner;
    }

    public void start(){
        boolean running = true;

        while (running) {
            printOptions();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                case "1" -> createClient();
                case "2" -> listClients();
                case "3" -> running = false;
                default -> System.out.println("Opción inválida. Por favor, intente de nuevo.");
            }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printOptions() {
        System.out.println("Client Menu:");
        System.out.println("1. Crear Cliente");
        System.out.println("2. Listar Clientes");
        System.out.println("3. Volver al Menú Principal");
        System.out.print("Ingrese su opción: ");
    }

    private void createClient() {
        System.out.print("Ingrese el nombre del cliente: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Ingrese el email del cliente: ");
        String email = scanner.nextLine().trim();

        System.out.print("Ingrese CUIT/CUIL del cliente: ");
        String cuitCuil = scanner.nextLine().trim();

        Client newClient = clientService.createClient(name, cuitCuil, email);
        System.out.println("Cliente creado exitosamente: " + newClient);
    }

    private void listClients() {
        List<Client> clients = clientService.getAllClients();
        if (clients.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            System.out.println("Clientes:");
            clients.forEach(client -> System.out.println(client));
        }
    }
}
