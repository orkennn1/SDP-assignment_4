package com.example.smartwatch.os;

import com.example.smartwatch.model.ActivityType;
import java.time.LocalTime;

public class ProprietaryOS implements OperatingSystem {
    @Override
    public void displayClock(LocalTime time) {
        System.out.println("[ProprietaryOS] Базовый дисплей: " + time);
    }

    @Override
    public void sendNotification(String title, String message) {
        System.out.printf("[ProprietaryOS] %s - %s%n", title, message);
    }

    @Override
    public void startApp(String appName) {
        System.out.println("[ProprietaryOS] App: " + appName + " (ограниченная поддержка)");
    }

    @Override
    public void track(ActivityType activity) {
        System.out.println("[ProprietaryOS] Трекинг (ограниченный): " + activity);
    }

    @Override
    public void syncWithCloud() {
        System.out.println("[ProprietaryOS] Синхронизация не поддерживается полностью.");
    }
}