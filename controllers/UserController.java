package controllers;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import models.User;
import utils.PrintLn;

public class UserController {
    private List<User> Users;
    private final String FILE_NAME = "data/users.data";

    public UserController() {
        this.Users = loadUsers();
    }

    public void addUser(User User) {
        Users.add(User);
        saveUsers();
    }

    public List<User> getUsers() {
        Collections.sort(Users);
        return Users;
    }

    public boolean hasAnyUser() {
        return !Users.isEmpty();
    }

    public User getFirstUser() {
        return Users.isEmpty() ? null : Users.get(0);
    }

    public void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(Users);
        } catch (IOException e) {
            PrintLn.printError(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private List<User> loadUsers() {
        File file = new File(FILE_NAME);
        if (!file.exists())
            return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<User>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}