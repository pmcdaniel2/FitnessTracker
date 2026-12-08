package tracker;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainGUI extends JFrame {
    private final ActivityTracker tracker = new ActivityTracker();

    private final Color backgroundColor = new Color(240, 245, 245);
    private final Color mainColor = new Color(40, 75, 85);
    private final Color buttonColor = new Color(65, 125, 130);
    private final Color lightTeal = new Color(220, 235, 235);

    private JTextField dateField;
    private JTextField durationField;
    private JTextField milesField;
    private JTextField caloriesField;
    private JComboBox<String> activityTypeBox;
    private JTextArea outputArea;
    private JLabel statisticsLabel;

    public MainGUI() {
        setTitle("Fitness Activity Tracker");
        setSize(760, 620);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(backgroundColor);

        buildGUI();
        refreshActivities();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                tracker.saveActivities();
                dispose();
            }
        });
    }

    private void buildGUI() {
        setLayout(new BorderLayout(12, 12));

        JLabel title = new JLabel("Fitness Activity Tracker", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(mainColor);
        title.setBorder(new EmptyBorder(18, 10, 8, 10));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(backgroundColor);
        centerPanel.setBorder(new EmptyBorder(0, 18, 10, 18));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        inputPanel.setBackground(lightTeal);
        inputPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(mainColor), "Enter Activity"));

        activityTypeBox = new JComboBox<>(new String[]{"Walking", "Running"});
        dateField = new JTextField();
        durationField = new JTextField();
        milesField = new JTextField();
        caloriesField = new JTextField();

        addInputRow(inputPanel, "Activity Type:", activityTypeBox);
        addInputRow(inputPanel, "Date (example: 12/08/2026):", dateField);
        addInputRow(inputPanel, "Duration (minutes):", durationField);
        addInputRow(inputPanel, "Distance (miles):", milesField);
        addInputRow(inputPanel, "Calories Burned:", caloriesField);

        centerPanel.add(inputPanel, BorderLayout.NORTH);

        outputArea = new JTextArea(12, 50);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 14));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setBackground(Color.WHITE);
        outputArea.setBorder(new EmptyBorder(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(mainColor), "Activity List"));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        statisticsLabel = new JLabel("Activities: 0 | Total Minutes: 0 | Total Calories: 0");
        statisticsLabel.setFont(new Font("Arial", Font.BOLD, 13));
        statisticsLabel.setForeground(mainColor);
        statisticsLabel.setBorder(new EmptyBorder(8, 4, 4, 4));
        centerPanel.add(statisticsLabel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        buttonPanel.setBackground(backgroundColor);

        addButton(buttonPanel, "Add Activity", e -> addActivity());
        addButton(buttonPanel, "View Activities", e -> refreshActivities());
        addButton(buttonPanel, "Search", e -> searchActivities());
        addButton(buttonPanel, "Update", e -> updateActivity());
        addButton(buttonPanel, "Delete", e -> deleteActivity());
        addButton(buttonPanel, "Clear", e -> clearFields());
        addButton(buttonPanel, "Save", e -> {
            tracker.saveActivities();
            JOptionPane.showMessageDialog(this, "Activities saved.");
        });

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addInputRow(JPanel panel, String label, JComponent field) {
        JLabel text = new JLabel(label);
        text.setFont(new Font("Arial", Font.BOLD, 13));
        text.setForeground(mainColor);
        panel.add(text);
        panel.add(field);
    }

    private void addButton(JPanel panel, String text, java.awt.event.ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(buttonColor);
        button.setFocusPainted(false);
        button.addActionListener(action);
        panel.add(button);
    }

    private Activity createActivityFromFields() {
        String type = (String) activityTypeBox.getSelectedItem();
        String date = dateField.getText().trim();

        if (date.isEmpty() || durationField.getText().trim().isEmpty()
                || milesField.getText().trim().isEmpty()
                || caloriesField.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Please fill in all fields.");
        }

        int duration = Integer.parseInt(durationField.getText().trim());
        double miles = Double.parseDouble(milesField.getText().trim());
        int calories = Integer.parseInt(caloriesField.getText().trim());

        if (duration <= 0 || miles < 0 || calories < 0) {
            throw new IllegalArgumentException("Duration must be above 0. Distance and calories cannot be negative.");
        }

        if ("Walking".equals(type)) {
            return new WalkingActivity(type, date, duration, miles, calories);
        }
        return new RunningActivity(type, date, duration, miles, calories);
    }

    private void addActivity() {
        try {
            tracker.addActivity(createActivityFromFields());
            refreshActivities();
            clearFields();
            JOptionPane.showMessageDialog(this, "Activity added and saved.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter numbers for duration, distance, and calories.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void refreshActivities() {
        outputArea.setText(tracker.displayActivities());
        updateStatistics();
    }

    private void searchActivities() {
        String search = JOptionPane.showInputDialog(this, "Enter an activity type or date to search:");
        if (search == null || search.trim().isEmpty()) return;

        Activity found = tracker.searchActivity(search);
        if (found == null) {
            outputArea.setText("No matching activity was found.");
        } else {
            outputArea.setText("Search Result:\n" + found);
        }
    }

    private void updateActivity() {
        String search = JOptionPane.showInputDialog(this,
                "Enter the activity type or date of the activity you want to update:");
        if (search == null || search.trim().isEmpty()) return;

        Activity found = tracker.searchActivity(search);
        if (found == null) {
            JOptionPane.showMessageDialog(this, "No matching activity was found.");
            return;
        }

        activityTypeBox.setSelectedItem(found.getActivityType());
        dateField.setText(found.getDate());
        durationField.setText(String.valueOf(found.getDuration()));
        milesField.setText(String.valueOf(found.getMiles()));
        caloriesField.setText(String.valueOf(found.getCaloriesBurned()));

        int choice = JOptionPane.showConfirmDialog(this,
                "The activity details have been placed in the fields. Edit them and click Add Activity to save the edited activity.\n\n"
                + "Click OK to remove the old entry now, or Cancel to leave it unchanged.",
                "Update Activity", JOptionPane.OK_CANCEL_OPTION);

        if (choice == JOptionPane.OK_OPTION) {
            int index = tracker.getActivities().indexOf(found);
            tracker.deleteActivity(index);
            refreshActivities();
            JOptionPane.showMessageDialog(this,
                    "Old activity removed. Edit the fields and click Add Activity to save the updated activity.");
        }
    }

    private void deleteActivity() {
        if (tracker.getActivities().isEmpty()) {
            JOptionPane.showMessageDialog(this, "There are no activities to delete.");
            return;
        }

        String[] choices = new String[tracker.getActivities().size()];
        for (int i = 0; i < choices.length; i++) {
            choices[i] = (i + 1) + ". " + tracker.getActivities().get(i);
        }

        String selected = (String) JOptionPane.showInputDialog(this,
                "Choose an activity to delete:", "Delete Activity",
                JOptionPane.QUESTION_MESSAGE, null, choices, choices[0]);

        if (selected == null) return;

        int index = Integer.parseInt(selected.substring(0, selected.indexOf('.'))) - 1;
        tracker.deleteActivity(index);
        refreshActivities();
        JOptionPane.showMessageDialog(this, "Activity deleted.");
    }

    private void updateStatistics() {
        int totalMinutes = 0;
        int totalCalories = 0;
        int count = tracker.getActivities().size();

        for (Activity activity : tracker.getActivities()) {
            totalMinutes += activity.getDuration();
            totalCalories += activity.getCaloriesBurned();
        }

        statisticsLabel.setText("Activities: " + count + " | Total Minutes: "
                + totalMinutes + " | Total Calories: " + totalCalories);
    }

    private void clearFields() {
        dateField.setText("");
        durationField.setText("");
        milesField.setText("");
        caloriesField.setText("");
        activityTypeBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}
