package interfaces;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import controllers.EventController;
import models.Event;
import utils.PrintLn;

public class EventInterface {
    private Scanner scanner;
    private EventController eventController;
    private DateTimeFormatter formatter;

    public EventInterface(Scanner scanner, EventController eventController) {
        this.scanner = scanner;
        this.eventController = eventController;
        this.formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    }

    public void registerEvent() {
        PrintLn.printHeader("CADASTRO DE EVENTO");
        System.out.print("Nome do Evento: ");
        String name = scanner.nextLine();
        System.out.print("Endereço: ");
        String addr = scanner.nextLine();
        System.out.print("Categoria (FEIRA, EXPOSICAO, CONCERTO, TEATRO, ESPORTE, SOCIAL ou OUTRO): ");
        String cat = scanner.nextLine();
        System.out.print("Data e Hora (dd/mm/aaaa hh:mm): ");
        LocalDateTime dt;
        try {
            dt = LocalDateTime.parse(scanner.nextLine(), formatter);
        } catch (Exception e) {
            PrintLn.printError("Formato de data inválido! Use o formato: dd/mm/aaaa hh:mm");
            PrintLn.printYellow("Tente novamente.");
            return;
        }
        System.out.print("Descrição: ");
        String desc = scanner.nextLine();

        try {
            eventController.addEvent(new Event(name, addr, cat, dt, desc));
            PrintLn.printSuccess("Evento cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            PrintLn.printError(e.getMessage());
            PrintLn.printYellow("Tente novamente.");
        }
    }

    public void listAllEvents() {
        PrintLn.printHeader("LISTA DE EVENTOS");

        if (eventController.getEvents().isEmpty()) {
            PrintLn.printYellow("Nenhum evento cadastrado.");
            return;
        }
        eventController.getEvents().forEach(e -> PrintLn.printGreen("\n" + e));
    }

    public void toggleEventConfirmation() {
        PrintLn.printHeader("CONFIRMAR/CANCELAR PRESENÇA");

        if (eventController.getEvents().isEmpty()) {
            PrintLn.printYellow("Nenhum evento cadastrado.");
            return;
        }

        for (int i = 0; i < eventController.getEvents().size(); i++) {
            System.out.println(i + " - " + eventController.getEvents().get(i).getName());
        }
        System.out.print("Escolha o índice: ");
        try {
            int idx = Integer.parseInt(scanner.nextLine());
            if (idx < 0 || idx >= eventController.getEvents().size()) {
                PrintLn.printError(
                        "Índice inválido! Escolha um número entre 0 e " + (eventController.getEvents().size() - 1));
                return;
            }
            Event ev = eventController.getEvents().get(idx);
            ev.setUserConfirmed(!ev.isUserConfirmed());
            eventController.saveEvents();
            PrintLn.printSuccess("Status alterado!");
        } catch (NumberFormatException e) {
            PrintLn.printError("Digite um número válido!");
        }
    }

    public void listConfirmedEvents() {
        PrintLn.printHeader("MEUS EVENTOS CONFIRMADOS");

        if (eventController.getEvents().stream()
                .filter(Event::isUserConfirmed).findFirst().isEmpty()) {
            PrintLn.printYellow("Nenhum evento confirmado.");
            return;
        }
        eventController.getEvents().stream()
                .filter(Event::isUserConfirmed)
                .forEach(e -> PrintLn.printGreen(e.toString()));
    }
}
