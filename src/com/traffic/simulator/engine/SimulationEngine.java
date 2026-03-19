package com.traffic.simulator.engine;

import com.traffic.simulator.entity.Vehicle;
import com.traffic.simulator.pattern.factory.VehicleFactory;
import com.traffic.simulator.util.LoggerUtil;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimulationEngine {
    private static final int TOTAL_VEHICLES = 15;
    private final TrafficEnvironment env = new TrafficEnvironment();

    public void startSimulation() {
        LoggerUtil.log("--- KHOI DONG HE THONG MO PHONG ---");
        env.init(); // Bat den giao thong

        ExecutorService pool = Executors.newFixedThreadPool(10);

        for (int i = 0; i < TOTAL_VEHICLES; i++) {
            Vehicle v = VehicleFactory.createRandomVehicle();
            v.setIntersection(env.getIntersection());
            pool.execute(v);

            try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }

        pool.shutdown();
        try {
            pool.awaitTermination(30, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            pool.shutdownNow();
        }
        LoggerUtil.log("--- KET THUC MO PHONG ---");
    }
}