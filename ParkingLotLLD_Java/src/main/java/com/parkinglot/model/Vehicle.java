package com.parkinglot.model;

import java.util.Objects;

public abstract class Vehicle {
    private final String licensePlate;
    private final VehicleType type;

    protected Vehicle(String licensePlate, VehicleType type) {
        if (licensePlate == null || licensePlate.isBlank()) {
            throw new IllegalArgumentException("License plate is required");
        }
        this.licensePlate = licensePlate.trim().toUpperCase();
        this.type = Objects.requireNonNull(type);
    }

    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
}
