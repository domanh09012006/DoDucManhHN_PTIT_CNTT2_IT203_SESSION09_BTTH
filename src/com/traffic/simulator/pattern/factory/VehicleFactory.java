package com.traffic.simulator.pattern.factory;

import com.traffic.simulator.entity.*;
import com.traffic.simulator.util.LoggerUtil;
import com.traffic.simulator.util.RandomUtil;
import java.util.concurrent.atomic.AtomicInteger;

public class VehicleFactory {
    private static final AtomicInteger counter = new AtomicInteger(1);

    public static Vehicle createRandomVehicle() {
        int rand = RandomUtil.getRandomInt(100);
        String id = "V" + String.format("%03d", counter.getAndIncrement());
        Vehicle v;

        if (rand < 45) v = new StandardVehicle(id, VehicleType.MOTORBIKE);
        else if (rand < 80) v = new StandardVehicle(id, VehicleType.CAR);
        else if (rand < 95) v = new StandardVehicle(id, VehicleType.TRUCK);
        else v = new PriorityVehicle(id, VehicleType.AMBULANCE);

        LoggerUtil.log("Factory san xuat: " + v.getType() + " (ID: " + id + ")");
        return v;
    }
}