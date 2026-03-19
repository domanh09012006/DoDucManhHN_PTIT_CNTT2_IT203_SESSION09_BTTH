package com.traffic.simulator.util;
import java.util.Random;

public class RandomUtil {
    private static final Random random = new Random();
    public static int getRandomInt(int bound) { return random.nextInt(bound); }
}