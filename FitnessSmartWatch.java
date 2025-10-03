package com.example.smartwatch.watch;

import com.example.smartwatch.model.ActivityType;
import com.example.smartwatch.os.OperatingSystem;

public class FitnessSmartWatch extends SmartWatch {
    public FitnessSmartWatch(OperatingSystem os, String modelName) {
        super(os, modelName);
    }
    @Override
    public void trackActivity(ActivityType activity) {
        os.track(activity);
        int calories = estimateCalories(activity);
        os.sendNotification("Тренировка", "Вы сожгли ~" + calories + " ккал");
    }
    private int estimateCalories(ActivityType activity) {
        return switch (activity) {
            case RUNNING -> 350;
            case CYCLING -> 300;
            case WALKING -> 120;
            case SLEEP -> 50;
        };
    }
}