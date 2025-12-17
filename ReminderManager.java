package Event_Reminder_System;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReminderManager {
    private ArrayList<Event> arr;

    public ReminderManager() {
        arr = new ArrayList<>();
    }

    public void addEvent(Event e) {
        arr.add(e);
        System.out.println("Event added successfully.");
    }

    public void viewEvents() {
        if (arr.isEmpty()) {
            System.out.println("No events to display.");
            return;
        }
        for (int i = 0; i < arr.size(); i++) {
            System.out.println((i + 1) + ". Title: " + arr.get(i).getTitle());
            System.out.println("   Description: " + arr.get(i).getDescription());
            System.out.println("   Date: " + arr.get(i).getDate());
        }
    }

    public void showEventsAlreadyHappened() {
        if (arr.isEmpty()) {
            System.out.println("No events to display.");
            return;
        }
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).getDate().isBefore(LocalDate.now())) {
                System.out.println((i + 1) + ". Title: " + arr.get(i).getTitle());
                System.out.println("   Description: " + arr.get(i).getDescription());
                System.out.println("   Date: " + arr.get(i).getDate());
            }
        }
    }

    public void removeEvent(int ind) {
        if (ind <= 0 || ind > arr.size()) {
            System.out.println("Invalid event index.");
            return;
        }
        arr.remove(ind - 1);
        System.out.println("Event removed successfully.");
    }

    public void removeEvent(Event e) {
        if (arr.remove(e)) {
            System.out.println("Event removed successfully.");
        } else {
            System.out.println("Event not found.");
        }
    }

    // For Swing UI
    public List<Event> getAllEvents() {
        return new ArrayList<>(arr);
    }

    public List<Event> getPastEvents() {
        List<Event> past = new ArrayList<>();
        for (Event e : arr) {
            if (e.getDate().isBefore(LocalDate.now())) {
                past.add(e);
            }
        }
        return past;
    }
}
