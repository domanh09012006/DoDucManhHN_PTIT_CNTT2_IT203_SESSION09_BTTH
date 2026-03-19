package com.traffic.simulator.entity;
import com.traffic.simulator.util.LoggerUtil;

public class StandardVehicle extends Vehicle {
    public StandardVehicle(String vehicleId, VehicleType type) { super(vehicleId, type); }
    @Override
    protected void approachIntersection() { LoggerUtil.log(vehicleId + " da den vach ke duong."); }
}