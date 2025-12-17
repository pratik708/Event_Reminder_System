package Event_Reminder_System;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Executer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReminderManager rm = new ReminderManager();

        while (true) {
            System.out.println("\n**** Event Menu ****");
            System.out.println("1. Add Event");
            System.out.println("2. View Events");
            System.out.println("3. Show Events Already Happened");
            System.out.println("4. Remove Event");
            System.out.println("5. Open UI");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter Title: ");
                    String t = sc.nextLine();
                    System.out.print("Enter Description: ");
                    String d = sc.nextLine();
                    System.out.print("Enter Date (yyyy-mm-dd): ");
                    String date = sc.nextLine();
                    try {
                        rm.addEvent(new Event(t, d, LocalDate.parse(date)));
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format. Please use yyyy-mm-dd.");
                    }
                    break;

                case 2:
                    rm.viewEvents();
                    break;

                case 3:
                    rm.showEventsAlreadyHappened();
                    break;

                case 4:
                    rm.viewEvents();
                    System.out.print("Enter index to remove: ");
                    int ind = sc.nextInt();
                    rm.removeEvent(ind);
                    break;

                case 5:
                    SwingUtilities.invokeLater(() -> {
                        EventReminderUI ui = new EventReminderUI(rm);
                        ui.setVisible(true);
                    });
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
