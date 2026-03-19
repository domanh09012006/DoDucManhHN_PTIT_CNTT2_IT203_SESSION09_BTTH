package com.traffic.simulator.engine;

import com.traffic.simulator.entity.Vehicle;
import com.traffic.simulator.util.LoggerUtil;
import java.util.concurrent.locks.ReentrantLock;

public class Intersection {
    private final ReentrantLock lock = new ReentrantLock();

    public void enter(Vehicle vehicle) {
        lock.lock();
        try {
            LoggerUtil.log("-> " + vehicle.getVehicleId() + " dang di qua nga tu...");
            Thread.sleep(1000); // Thoi gian xe di qua
            LoggerUtil.log("<- " + vehicle.getVehicleId() + " da qua thanh cong.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }
}