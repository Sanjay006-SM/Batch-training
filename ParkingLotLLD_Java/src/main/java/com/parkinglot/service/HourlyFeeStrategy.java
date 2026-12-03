package com.parkinglot.service;

import com.parkinglot.model.VehicleType;
import java.time.Duration;

public class HourlyFeeStrategy implements FeeStrategy {
    @Override
    public double calculateFee(VehicleType type, Duration duration) {
        long hours = Math.max(1, (long) Math.ceil(duration.toMinutes() / 60.0));
        double rate = switch (type) {
            case MOTORCYCLE -> 20.0;
            case CAR -> 40.0;
            case TRUCK -> 70.0;
        };
        return hours * rate;
    }
}
