package com.traffic.simulator.engine;

import com.traffic.simulator.pattern.observer.TrafficLight;

public class TrafficEnvironment {
    private final Intersection intersection = new Intersection();
    private final TrafficLight trafficLight = new TrafficLight();

    public void init() {
        Thread lightThread = new Thread(trafficLight, "TrafficLight");
        lightThread.setDaemon(true);
        lightThread.start();
    }

    public Intersection getIntersection() { return intersection; }
    public TrafficLight getTrafficLight() { return trafficLight; }
}