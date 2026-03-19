package com.traffic.simulator.util;

public class LoggerUtil {
    private static final long START_TIME = System.currentTimeMillis();

    public static synchronized void log(String message) {
        long elapsed = (System.currentTimeMillis() - START_TIME) / 1000;
        System.out.printf("[Time: %2ds] [%-20s] %s\n", elapsed, Thread.currentThread().getName(), message);
    }
}