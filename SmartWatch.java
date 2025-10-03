package com.example.smartwatch.watch;

import com.example.smartwatch.model.ActivityType;
import com.example.smartwatch.os.OperatingSystem;
import java.time.LocalTime;

public abstract class SmartWatch {
    protected final OperatingSystem os;
    protected final String modelName;

    public SmartWatch(OperatingSystem os, String modelName) {
        if (os == null) {
            throw new IllegalArgumentException("OperatingSystem must not be null");
        }
        if (modelName == null || modelName.isEmpty()) {
            throw new IllegalArgumentException("Model name must not be null or empty");
        }
        this.os = os;
        this.modelName = modelName;
    }

    public void showTime() {
        os.displayClock(LocalTime.now());
    }

    public void notifyUser(String title, String message) {
        os.sendNotification(title, message);
    }

    public void startApp(String appName) {
        os.startApp(appName);
    }

    public void sync() {
        os.syncWithCloud();
    }

    public abstract void trackActivity(ActivityType activity);
}