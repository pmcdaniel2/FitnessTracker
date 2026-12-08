package tracker;

public class RunningActivity extends Activity {
    private static final long serialVersionUID = 1L;

    public RunningActivity(String activityType, String date, int duration, double miles, int caloriesBurned) {
        super(activityType, date, duration, miles, caloriesBurned);
    }
}
