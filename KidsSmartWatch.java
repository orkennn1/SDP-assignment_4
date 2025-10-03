package com.example.smartwatch.watch;

import com.example.smartwatch.model.ActivityType;
import com.example.smartwatch.os.OperatingSystem;

public class KidsSmartWatch extends SmartWatch {
    public KidsSmartWatch(OperatingSystem os, String modelName) {
        super(os, modelName);
    }
    @Override
    public void trackActivity(ActivityType activity) {
        os.track(activity);
        os.sendNotification("KidsWatch", "Ребёнок в " + activity + " — всё в порядке.");
    }
    @Override
    public void startApp(String appName) {
        if (appName == null || appName.isEmpty()) {
            throw new IllegalArgumentException("App name must not be null or empty");
        }
        if ("Game".equalsIgnoreCase(appName)) {
            os.sendNotification("KidsWatch", "Запуск игр заблокирован родителем.");
            return;
        }
        super.startApp(appName);
    }
}