package com.parkinglot.model;

import java.util.Objects;

public class ParkingSpot {
    private final String id;
    private final SpotType type;
    private Vehicle parkedVehicle;

    public ParkingSpot(String id, SpotType type) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Spot id is required");
        this.id = id;
        this.type = Objects.requireNonNull(type);
    }

    public synchronized boolean canFit(Vehicle vehicle) {
        if (parkedVehicle != null) return false;
        return switch (vehicle.getType()) {
            case MOTORCYCLE -> true;
            case CAR -> type == SpotType.COMPACT || type == SpotType.LARGE;
            case TRUCK -> type == SpotType.LARGE;
        };
    }

    public synchronized void park(Vehicle vehicle) {
        if (!canFit(vehicle)) throw new IllegalStateException("Spot is unavailable or incompatible");
        parkedVehicle = vehicle;
    }

    public synchronized Vehicle removeVehicle() {
        if (parkedVehicle == null) throw new IllegalStateException("Spot is already empty");
        Vehicle vehicle = parkedVehicle;
        parkedVehicle = null;
        return vehicle;
    }

    public synchronized boolean isAvailable() { return parkedVehicle == null; }
    public String getId() { return id; }
    public SpotType getType() { return type; }
    public synchronized Vehicle getParkedVehicle() { return parkedVehicle; }
}
