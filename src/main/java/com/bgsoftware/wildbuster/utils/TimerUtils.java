package com.bgsoftware.wildbuster.utils;

import java.util.Timer;
import java.util.TimerTask;

public final class TimerUtils {

    public static void runTimer(Timer timer, Object lock, Runnable runnable, long period){
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                synchronized (lock) {
                    runnable.run();
                }
            }
        }, 0L, period * 50);
    }

}
