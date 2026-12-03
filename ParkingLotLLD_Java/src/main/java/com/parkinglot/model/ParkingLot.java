package com.parkinglot.model;

import java.util.*;

public class ParkingLot {
    private final String name;
    private final List<ParkingFloor> floors;

    public ParkingLot(String name, List<ParkingFloor> floors) {
        this.name = Objects.requireNonNull(name);
        this.floors = new ArrayList<>(Objects.requireNonNull(floors));
    }

    public Optional<SpotLocation> findSpot(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            Optional<ParkingSpot> spot = floor.findAvailableSpot(vehicle);
            if (spot.isPresent()) return Optional.of(new SpotLocation(floor, spot.get()));
        }
        return Optional.empty();
    }

    public String getName() { return name; }
    public List<ParkingFloor> getFloors() { return Collections.unmodifiableList(floors); }

    public record SpotLocation(ParkingFloor floor, ParkingSpot spot) {}
}
