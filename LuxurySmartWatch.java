package com.example.smartwatch.watch;

import com.example.smartwatch.model.ActivityType;
import com.example.smartwatch.os.OperatingSystem;

public class LuxurySmartWatch extends SmartWatch {
    public LuxurySmartWatch(OperatingSystem os, String modelName) {
        super(os, modelName);
    }
    @Override
    public void showTime() {
        System.out.println("[" + modelName + "] Премиум-режим времени:");
        super.showTime();
    }
    @Override
    public void trackActivity(ActivityType activity) {
        os.track(activity);
        os.sendNotification("LuxuryWatch", "Данные активности сохранены в защищённом хранилище.");
    }
}