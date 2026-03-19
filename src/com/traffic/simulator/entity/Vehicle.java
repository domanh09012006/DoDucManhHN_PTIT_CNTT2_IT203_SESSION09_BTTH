package com.traffic.simulator.entity;

import com.traffic.simulator.engine.Intersection;
import com.traffic.simulator.util.LoggerUtil;

public abstract class Vehicle implements Runnable {
    protected String vehicleId;
    protected VehicleType type;
    protected Intersection intersection;

    public Vehicle(String vehicleId, VehicleType type) {
        this.vehicleId = vehicleId;
        this.type = type;
    }

    public void setIntersection(Intersection intersection) { this.intersection = intersection; }
    public String getVehicleId() { return vehicleId; }
    public VehicleType getType() { return type; }

    @Override
    public void run() {
        try {
            LoggerUtil.log(vehicleId + " dang tien den nga tu...");
            Thread.sleep((long) (Math.random() * 2000 + 1000));
            approachIntersection();
            intersection.enter(this);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected abstract void approachIntersection() throws InterruptedException;
}