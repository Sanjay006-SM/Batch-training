package com.parkinglot.model;

import java.time.Instant;
import java.util.UUID;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final int floorNumber;
    private final String spotId;
    private final Instant entryTime;
    private Instant exitTime;
    private double fee;

    public ParkingTicket(Vehicle vehicle, int floorNumber, String spotId) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.floorNumber = floorNumber;
        this.spotId = spotId;
        this.entryTime = Instant.now();
    }

    public void close(Instant exitTime, double fee) {
        if (this.exitTime != null) throw new IllegalStateException("Ticket already closed");
        this.exitTime = exitTime;
        this.fee = fee;
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public int getFloorNumber() { return floorNumber; }
    public String getSpotId() { return spotId; }
    public Instant getEntryTime() { return entryTime; }
    public Instant getExitTime() { return exitTime; }
    public double getFee() { return fee; }
    public boolean isActive() { return exitTime == null; }
}
