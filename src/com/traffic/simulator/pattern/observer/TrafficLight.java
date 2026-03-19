package com.traffic.simulator.pattern.observer;

import com.traffic.simulator.pattern.state.GreenState;
import com.traffic.simulator.pattern.state.TrafficLightState;
import java.util.ArrayList;
import java.util.List;

public class TrafficLight implements Subject, Runnable {
    private final List<Observer> observers = new ArrayList<>();
    private TrafficLightState currentState;

    public TrafficLight() { this.currentState = new GreenState(); }

    public void setState(TrafficLightState state) {
        this.currentState = state;
        notifyObservers();
    }

    @Override
    public void attach(Observer observer) {
        synchronized (observers) { observers.add(observer); }
    }

    @Override
    public void notifyObservers() {
        synchronized (observers) {
            for (Observer o : observers) { o.update(currentState.getColor()); }
        }
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) { currentState.handle(this); }
    }
}