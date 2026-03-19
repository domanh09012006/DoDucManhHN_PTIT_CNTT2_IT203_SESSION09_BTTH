package com.traffic.simulator.exception;

public class TrafficJamException extends RuntimeException {
    public TrafficJamException(String message) { super("[TRAFFIC JAM] " + message); }
}