package com.traffic.simulator.pattern.state;

import com.traffic.simulator.pattern.observer.TrafficLight;
import com.traffic.simulator.util.LoggerUtil;

public class GreenState implements TrafficLightState {
    @Override
    public void handle(TrafficLight light) {
        LoggerUtil.log("[DEN GIAO THONG] Mau XANH (5s)");
        try { Thread.sleep(5000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        light.setState(new YellowState());
    }
    @Override
    public String getColor() { return "GREEN"; }
}