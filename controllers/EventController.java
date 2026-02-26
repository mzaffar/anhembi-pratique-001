package controllers;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import models.Event;
import utils.PrintLn;

public class EventController {
    private List<Event> events;
    private final String FILE_NAME = "data/events.data";

    public EventController() {
        this.events = loadEvents();
    }

    public void addEvent(Event event) {
        events.add(event);
        saveEvents();
    }

    public List<Event> getEvents() {
        Collections.sort(events);
        return events;
    }

    public void saveEvents() {

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(events);
        } catch (IOException e) {
            PrintLn.printError(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private List<Event> loadEvents() {
        File file = new File(FILE_NAME);
        if (!file.exists())
            return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Event>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}