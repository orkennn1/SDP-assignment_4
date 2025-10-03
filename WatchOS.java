package com.example.smartwatch.os;

import com.example.smartwatch.model.ActivityType;
import java.time.LocalTime;

public class WatchOS implements OperatingSystem {
    @Override
    public void displayClock(LocalTime time) {
        System.out.println("[WatchOS] Элегантные аналоговые часы: " + time);
    }

    @Override
    public void sendNotification(String title, String message) {
        System.out.printf("[WatchOS] Глубокое уведомление — %s: %s%n", title, message);
    }

    @Override
    public void startApp(String appName) {
        System.out.println("[WatchOS] Открытие: " + appName);
    }

    @Override
    public void track(ActivityType activity) {
        System.out.println("[WatchOS] Специальный модуль трекинга: " + activity);
    }

    @Override
    public void syncWithCloud() {
        System.out.println("[WatchOS] Данные синхронизированы с iCloud-подобным сервисом.");
    }
}