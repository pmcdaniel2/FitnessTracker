package tracker;

import java.io.*;
import java.util.ArrayList;

public class ActivityTracker {
    private ArrayList<Activity> activities;
    private static final String FILE_NAME = "activities.dat";

    public ActivityTracker() {
        activities = new ArrayList<>();
        loadActivities();
    }

    public void addActivity(Activity activity) {
        activities.add(activity);
        saveActivities();
    }

    public Activity searchActivity(String searchText) {
        if (searchText == null) return null;
        String search = searchText.trim().toLowerCase();

        for (Activity activity : activities) {
            if (activity.getActivityType().toLowerCase().contains(search)
                    || activity.getDate().toLowerCase().contains(search)) {
                return activity;
            }
        }
        return null;
    }

    public String displayActivities() {
        if (activities.isEmpty()) return "No activities have been added yet.";

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < activities.size(); i++) {
            result.append(i + 1).append(". ").append(activities.get(i)).append("\n");
        }
        return result.toString();
    }

    public boolean deleteActivity(int index) {
        if (index < 0 || index >= activities.size()) return false;
        activities.remove(index);
        saveActivities();
        return true;
    }

    public ArrayList<Activity> getActivities() {
        return activities;
    }

    public void saveActivities() {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(activities);
        } catch (IOException e) {
            System.out.println("Could not save activities: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadActivities() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            Object savedData = input.readObject();
            if (savedData instanceof ArrayList<?>) {
                activities = (ArrayList<Activity>) savedData;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load saved activities: " + e.getMessage());
            activities = new ArrayList<>();
        }
    }
}
