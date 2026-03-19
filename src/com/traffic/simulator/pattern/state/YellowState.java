package com.traffic.simulator.pattern.state;

import com.traffic.simulator.pattern.observer.TrafficLight;
import com.traffic.simulator.util.LoggerUtil;

public class YellowState implements TrafficLightState {
    @Override
    public void handle(TrafficLight light) {
        LoggerUtil.log("[DEN GIAO THONG] Mau VANG (2s)");
        try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        light.setState(new RedState());
    }

    @Override
    public String getColor() { return "YELLOW"; }
}