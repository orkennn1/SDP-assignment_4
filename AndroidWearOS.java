package com.example.smartwatch.os;

import com.example.smartwatch.model.ActivityType;
import java.time.LocalTime;

public class AndroidWearOS implements OperatingSystem {
    @Override
    public void displayClock(LocalTime time) {
        System.out.println("[AndroidWear] Цифровые часы: " + time);
    }

    @Override
    public void sendNotification(String title, String message) {
        System.out.printf("[AndroidWear] Уведомление — %s: %s%n", title, message);
    }

    @Override
    public void startApp(String appName) {
        System.out.println("[AndroidWear] Запуск приложения: " + appName);
    }

    @Override
    public void track(ActivityType activity) {
        System.out.println("[AndroidWear] Трекинг активности: " + activity);
    }

    @Override
    public void syncWithCloud() {
        System.out.println("[AndroidWear] Синхронизация с облаком завершена.");
    }
}