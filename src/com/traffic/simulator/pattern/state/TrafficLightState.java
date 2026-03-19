package com.traffic.simulator.pattern.state;
import com.traffic.simulator.pattern.observer.TrafficLight;

public interface TrafficLightState {
    void handle(TrafficLight light);
    String getColor();
}