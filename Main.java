package com.example.smartwatch;

import com.example.smartwatch.model.ActivityType;
import com.example.smartwatch.os.AndroidWearOS;
import com.example.smartwatch.os.OperatingSystem;
import com.example.smartwatch.os.ProprietaryOS;
import com.example.smartwatch.os.WatchOS;
import com.example.smartwatch.watch.FitnessSmartWatch;
import com.example.smartwatch.watch.KidsSmartWatch;
import com.example.smartwatch.watch.LuxurySmartWatch;
import com.example.smartwatch.watch.SmartWatch;

public class Main {
    public static void main(String[] args) {
        OperatingSystem android = new AndroidWearOS();
        OperatingSystem watchOS = new WatchOS();
        OperatingSystem propOS = new ProprietaryOS();

        SmartWatch fitAndroid = new FitnessSmartWatch(android, "FitPro 1");
        SmartWatch luxWatch = new LuxurySmartWatch(watchOS, "LuxTime X");
        SmartWatch kidsProp = new KidsSmartWatch(propOS, "Kiddo 2");

        fitAndroid.showTime();
        fitAndroid.trackActivity(ActivityType.RUNNING);
        fitAndroid.sync();

        System.out.println("----");

        luxWatch.showTime();
        luxWatch.notifyUser("Почта", "Новое письмо от Alice");
        luxWatch.trackActivity(ActivityType.WALKING);

        System.out.println("----");

        kidsProp.showTime();
        kidsProp.startApp("Game");
        kidsProp.trackActivity(ActivityType.WALKING);
    }
}