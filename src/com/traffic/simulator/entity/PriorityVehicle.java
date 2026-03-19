package com.traffic.simulator.entity;
import com.traffic.simulator.util.LoggerUtil;

public class PriorityVehicle extends Vehicle {
    public PriorityVehicle(String vehicleId, VehicleType type) { super(vehicleId, type); }
    @Override
    protected void approachIntersection() { LoggerUtil.log("HU COI! " + vehicleId + " yeu cau nhuong duong!"); }
}