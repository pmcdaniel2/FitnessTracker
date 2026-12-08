package tracker;

import java.io.Serializable;

public abstract class Activity implements Serializable {
    private static final long serialVersionUID = 1L;

    private String activityType;
    private String date;
    private int duration;
    private double miles;
    private int caloriesBurned;

    public Activity(String activityType, String date, int duration, double miles, int caloriesBurned) {
        this.activityType = activityType;
        this.date = date;
        this.duration = duration;
        this.miles = miles;
        this.caloriesBurned = caloriesBurned;
    }

    public String getActivityType() { return activityType; }
    public String getDate() { return date; }
    public int getDuration() { return duration; }
    public double getMiles() { return miles; }
    public int getCaloriesBurned() { return caloriesBurned; }

    public void setActivityType(String activityType) { this.activityType = activityType; }
    public void setDate(String date) { this.date = date; }
    public void setDuration(int duration) { this.duration = duration; }
    public void setMiles(double miles) { this.miles = miles; }
    public void setCaloriesBurned(int caloriesBurned) { this.caloriesBurned = caloriesBurned; }

    @Override
    public String toString() {
        return activityType + " | Date: " + date + " | Duration: " + duration
                + " min | Distance: " + miles + " miles | Calories: " + caloriesBurned;
    }
}
