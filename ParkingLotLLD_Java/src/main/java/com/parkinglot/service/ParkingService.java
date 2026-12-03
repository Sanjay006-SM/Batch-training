package com.parkinglot.service;

import com.parkinglot.model.*;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingService {
    private final ParkingLot parkingLot;
    private final FeeStrategy feeStrategy;
    private final Map<String, ParkingTicket> activeTickets = new ConcurrentHashMap<>();

    public ParkingService(ParkingLot parkingLot, FeeStrategy feeStrategy) {
        this.parkingLot = Objects.requireNonNull(parkingLot);
        this.feeStrategy = Objects.requireNonNull(feeStrategy);
    }

    public synchronized ParkingTicket parkVehicle(Vehicle vehicle) {
        Objects.requireNonNull(vehicle);
        ParkingLot.SpotLocation location = parkingLot.findSpot(vehicle)
                .orElseThrow(() -> new IllegalStateException("No compatible parking spot available"));
        location.spot().park(vehicle);
        ParkingTicket ticket = new ParkingTicket(vehicle,
                location.floor().getFloorNumber(), location.spot().getId());
        activeTickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public synchronized double unparkVehicle(String ticketId) {
        ParkingTicket ticket = activeTickets.remove(ticketId);
        if (ticket == null || !ticket.isActive()) {
            throw new IllegalArgumentException("Invalid or inactive ticket");
        }

        ParkingFloor floor = parkingLot.getFloors().stream()
                .filter(f -> f.getFloorNumber() == ticket.getFloorNumber())
                .findFirst().orElseThrow(() -> new IllegalStateException("Ticket floor not found"));

        ParkingSpot spot = floor.getSpots().stream()
                .filter(s -> s.getId().equals(ticket.getSpotId()))
                .findFirst().orElseThrow(() -> new IllegalStateException("Ticket spot not found"));

        spot.removeVehicle();
        Instant exit = Instant.now();
        double fee = feeStrategy.calculateFee(ticket.getVehicle().getType(),
                Duration.between(ticket.getEntryTime(), exit));
        ticket.close(exit, fee);
        return fee;
    }

    public int getAvailableSpotCount() {
        return parkingLot.getFloors().stream().mapToInt(ParkingFloor::getAvailableSpotCount).sum();
    }
}
