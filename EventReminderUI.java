package Event_Reminder_System;

import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;

public class EventReminderUI extends JFrame {
    private ReminderManager manager;
    private DefaultListModel<Event> listModel;
    private JList<Event> eventList;

    public EventReminderUI(ReminderManager manager) {
        this.manager = manager;

        setTitle("Event Reminder System");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        JTextField titleField = new JTextField();
        JTextField descField = new JTextField();
        JTextField dateField = new JTextField("yyyy-mm-dd");

        JButton addButton = new JButton("Add Event");

        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descField);
        inputPanel.add(new JLabel("Date (yyyy-mm-dd):"));
        inputPanel.add(dateField);
        inputPanel.add(addButton);

        listModel = new DefaultListModel<>();
        eventList = new JList<>(listModel);
        eventList.setCellRenderer(new EventCellRenderer());
        JScrollPane scrollPane = new JScrollPane(eventList);

        JPanel actionPanel = new JPanel();
        JButton removeButton = new JButton("Remove Selected");
        JButton showPastButton = new JButton("Show Past Events");
        JButton showAllButton = new JButton("Show All Events");

        actionPanel.add(removeButton);
        actionPanel.add(showPastButton);
        actionPanel.add(showAllButton);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            try {
                String title = titleField.getText().trim();
                String desc = descField.getText().trim();
                LocalDate date = LocalDate.parse(dateField.getText().trim());

                if (title.isEmpty() || desc.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields!");
                    return;
                }

                manager.addEvent(new Event(title, desc, date));
                refreshEventList(manager.getAllEvents());
                titleField.setText("");
                descField.setText("");
                dateField.setText("yyyy-mm-dd");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format!");
            }
        });

        removeButton.addActionListener(e -> {
            Event selected = eventList.getSelectedValue();
            if (selected != null) {
                manager.removeEvent(selected);
                refreshEventList(manager.getAllEvents());
            }
        });

        showPastButton.addActionListener(e -> {
            refreshEventList(manager.getPastEvents());
        });

        showAllButton.addActionListener(e -> {
            refreshEventList(manager.getAllEvents());
        });

        refreshEventList(manager.getAllEvents());
    }

    private void refreshEventList(List<Event> events) {
        listModel.clear();
        for (Event e : events) {
            listModel.addElement(e);
        }
    }

    private class EventCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            if (value instanceof Event) {
                Event event = (Event) value;
                LocalDate today = LocalDate.now();

                if (event.getDate().isBefore(today)) {
                    c.setForeground(Color.RED);
                } else if (event.getDate().isEqual(today)) {
                    c.setForeground(new Color(0, 128, 0));
                } else {
                    c.setForeground(Color.BLACK);
                }

                setText(event.getTitle() + " - " + event.getDescription() + " (" + event.getDate() + ")");
            }
            return c;
        }
    }
}
