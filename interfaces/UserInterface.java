package interfaces;

import java.util.Scanner;
import controllers.UserController;
import models.User;
import utils.PrintLn;

public class UserInterface {
    private Scanner scanner;
    private UserController userController;

    public UserInterface(Scanner scanner, UserController userController) {
        this.scanner = scanner;
        this.userController = userController;
    }

    public void registerUser() {
        PrintLn.printHeader("CADASTRO DE USUÁRIO");

        // Verificar se já existe algum usuário
        if (userController.hasAnyUser()) {
            PrintLn.printYellow("Já existe um usuário cadastrado no sistema.");
            System.out.println("\nDados do usuário existente:");
            User existingUser = userController.getFirstUser();
            System.out.println("Nome: " + existingUser.getName());
            System.out.println("Email: " + existingUser.getEmail());
            System.out.println("Estado: " + existingUser.getEstado());
            return;
        }

        System.out.print("Nome: ");
        String userName = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Estado: (Sigla, ex: SP) ");
        String state = scanner.nextLine();

        try {
            userController.addUser(new User(userName, email, state));
            PrintLn.printSuccess("Usuário cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            PrintLn.printError(e.getMessage());
            PrintLn.printYellow("Tente novamente.");
        }
    }
}
