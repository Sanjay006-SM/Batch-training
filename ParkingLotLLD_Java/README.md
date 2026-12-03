# Parking Lot — Low-Level Design (Java)

A console-based, in-memory parking lot design demonstrating OOP, encapsulation, composition, interfaces, and the Strategy pattern.

## Requirements covered
- Multiple floors and parking spots
- Spot types: MOTORCYCLE, COMPACT, LARGE
- Vehicle types: MOTORCYCLE, CAR, TRUCK
- Park a vehicle in a compatible available spot
- Generate a parking ticket with entry time
- Unpark using a ticket ID and calculate parking fee
- Track spot availability
- Thread-safe park/unpark operations at the parking-lot service boundary

## Run
Requires Java 17 or newer.

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.parkinglot.Main
```

## Main design
- `ParkingLot`: owns floors and coordinates parking operations.
- `ParkingFloor`: manages the spots on one floor.
- `ParkingSpot`: represents one spot and enforces compatibility/occupancy.
- `Vehicle` and subclasses: model different vehicle types.
- `ParkingTicket`: records the vehicle, spot, and entry time.
- `FeeStrategy`: pluggable fee calculation strategy.
- `ParkingService`: exposes park/unpark use cases.

## Extension ideas
Add reservations, payment processing, EV charging spots, lost-ticket handling, persistence, and different fee strategies.
