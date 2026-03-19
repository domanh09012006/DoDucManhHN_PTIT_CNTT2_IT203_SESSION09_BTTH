package com.traffic.simulator.pattern.observer;
public interface Subject {
    void attach(Observer observer);
    void notifyObservers();
}