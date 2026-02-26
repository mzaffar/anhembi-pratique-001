import java.util.Scanner;

import controllers.EventController;
import controllers.UserController;
import controllers.MenuController;
import interfaces.UserInterface;
import interfaces.EventInterface;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EventController eventController = new EventController();
        UserController userController = new UserController();

        UserInterface userInterface = new UserInterface(sc, userController);
        EventInterface eventInterface = new EventInterface(sc, eventController);
        MenuController menuController = new MenuController(sc, userInterface, eventInterface);

        menuController.showMainMenu();
        sc.close();
    }
}