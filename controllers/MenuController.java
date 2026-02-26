package controllers;

import java.util.Scanner;
import interfaces.UserInterface;
import interfaces.EventInterface;
import utils.PrintLn;

public class MenuController {
    private Scanner scanner;
    private UserInterface userInterface;
    private EventInterface eventInterface;

    public MenuController(Scanner scanner, UserInterface userInterface, EventInterface eventInterface) {
        this.scanner = scanner;
        this.userInterface = userInterface;
        this.eventInterface = eventInterface;
    }

    public void showMainMenu() {
        while (true) {
            PrintLn.printHeader("SISTEMA DE EVENTOS");
            System.out.println("1. Cadastrar Usuário");
            System.out.println("2. Cadastrar Evento");
            System.out.println("3. Listar Todos os Eventos");
            System.out.println("4. Confirmar/Cancelar Presença");
            System.out.println("5. Ver Meus Eventos Confirmados");
            System.out.println("0. Sair");

            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 0) {
                break;
            }

            processMenuChoice(choice);
        }
    }

    private void processMenuChoice(int choice) {
        switch (choice) {
            case 1:
                userInterface.registerUser();
                break;
            case 2:
                eventInterface.registerEvent();
                break;
            case 3:
                eventInterface.listAllEvents();
                break;
            case 4:
                eventInterface.toggleEventConfirmation();
                break;
            case 5:
                eventInterface.listConfirmedEvents();
                break;
            default:
                PrintLn.printError("Opção inválida!");
        }
    }
}
