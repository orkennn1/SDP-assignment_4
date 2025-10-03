package com.example.smartwatch.os;

import com.example.smartwatch.model.ActivityType;
import java.time.LocalTime;

public interface OperatingSystem {
    void displayClock(LocalTime time);
    void sendNotification(String title, String message);
    void startApp(String appName);
    void track(ActivityType activity);
    void syncWithCloud();
}