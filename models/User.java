package models;

import java.io.Serializable;

public class User implements Serializable, Comparable<User> {
    private String name;
    private String email;
    private String estado;

    public User(String name, String email, String estado) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Email inválido");
        }
        if (estado == null || estado.length() != 2) {
            throw new IllegalArgumentException("Estado deve ter 2 caracteres");
        }

        String[] estadosValidos = { "AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO",
                "MA", "MT", "MS", "MG", "PA", "PB", "PR", "PE", "PI",
                "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO" };

        boolean estadoValido = false;
        for (String estadoValidoStr : estadosValidos) {
            if (estado.toUpperCase().equals(estadoValidoStr)) {
                estadoValido = true;
                break;
            }
        }

        if (!estadoValido) {
            throw new IllegalArgumentException("Estado inválido. Use uma sigla válida (ex: SP, RJ, MG)");
        }

        this.name = name;
        this.email = email;
        this.estado = estado.toUpperCase();
    }

    // Getters e Setters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s", name, email, estado);
    }

    @Override
    public int compareTo(User other) {
        return this.name.compareTo(other.name);
    }
}