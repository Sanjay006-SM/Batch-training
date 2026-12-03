package com.parkinglot;

import com.parkinglot.model.*;
import com.parkinglot.service.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ParkingFloor ground = new ParkingFloor(0, List.of(
                new ParkingSpot("G-M1", SpotType.MOTORCYCLE),
                new ParkingSpot("G-C1", SpotType.COMPACT),
                new ParkingSpot("G-L1", SpotType.LARGE)
        ));
        ParkingFloor first = new ParkingFloor(1, List.of(
                new ParkingSpot("F-C1", SpotType.COMPACT),
                new ParkingSpot("F-L1", SpotType.LARGE)
        ));

        ParkingLot lot = new ParkingLot("City Center Parking", List.of(ground, first));
        ParkingService service = new ParkingService(lot, new HourlyFeeStrategy());

        System.out.println("Parking lot: " + lot.getName());
        System.out.println("Available spots: " + service.getAvailableSpotCount());

        ParkingTicket ticket = service.parkVehicle(new Car("TN 39 AB 1234"));
        System.out.println("\nVehicle parked successfully");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Floor: " + ticket.getFloorNumber());
        System.out.println("Spot: " + ticket.getSpotId());
        System.out.println("Available spots: " + service.getAvailableSpotCount());

        double fee = service.unparkVehicle(ticket.getTicketId());
        System.out.println("\nVehicle exited. Parking fee: Rs. " + fee);
        System.out.println("Available spots: " + service.getAvailableSpotCount());
    }
}
