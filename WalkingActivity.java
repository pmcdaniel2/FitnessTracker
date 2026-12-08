package tracker;

public class WalkingActivity extends Activity {
    private static final long serialVersionUID = 1L;

    public WalkingActivity(String activityType, String date, int duration, double miles, int caloriesBurned) {
        super(activityType, date, duration, miles, caloriesBurned);
    }
}
