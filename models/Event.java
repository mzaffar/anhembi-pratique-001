package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event implements Serializable, Comparable<Event> {
    private String name;
    private String address;
    private String category;
    private LocalDateTime dateTime;
    private String description;
    private boolean userConfirmed;

    public Event(String name, String address, String category, LocalDateTime dateTime, String description) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do evento não pode ser vazio");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço não pode ser vazio");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Categoria não pode ser vazia");
        }
        if (dateTime == null) {
            throw new IllegalArgumentException("Data e hora não podem ser nulas");
        }
        if (dateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Data do evento não pode ser no passado");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia");
        }

        String[] categoriasValidas = { "FEIRA", "EXPOSICAO", "CONCERTO", "TEATRO", "ESPORTE", "SOCIAL", "OUTRO" };

        boolean categoriaValida = false;
        for (String categoriaValidaStr : categoriasValidas) {
            if (category.toUpperCase().equals(categoriaValidaStr)) {
                categoriaValida = true;
                break;
            }
        }

        if (!categoriaValida) {
            throw new IllegalArgumentException(
                    "Categoria inválida. Use uma categoria válida (FEIRA, EXPOSICAO, CONCERTO, TEATRO, ESPORTE, SOCIAL ou OUTRO)");
        }

        this.name = name.trim();
        this.address = address.trim();
        this.category = category.toUpperCase();
        this.dateTime = dateTime;
        this.description = description.trim();
        this.userConfirmed = false;
    }

    // Getters e Setters
    public String getName() {
        return name;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public boolean isUserConfirmed() {
        return userConfirmed;
    }

    public void setUserConfirmed(boolean userConfirmed) {
        this.userConfirmed = userConfirmed;
    }

    @Override
    public int compareTo(Event other) {
        return this.dateTime.compareTo(other.dateTime);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String status = dateTime.isBefore(LocalDateTime.now()) ? "[ENCERRADO]"
                : (dateTime.isAfter(LocalDateTime.now().minusHours(2)) && dateTime.isBefore(LocalDateTime.now())
                        ? "[OCORRENDO AGORA]"
                        : "[PROGRAMADO]");

        return String.format(
                "Status: %s\nNome: %s\nCategoria: %s\nData/Hora: %s\nLocal: %s\nDescrição: %s\nConfirmado: %s",
                status, name, category, dateTime.format(formatter), address, description,
                (userConfirmed ? "Sim" : "Não"));
    }
}