package com.parkinglot.service;

import com.parkinglot.model.VehicleType;
import java.time.Duration;

public interface FeeStrategy {
    double calculateFee(VehicleType vehicleType, Duration duration);
}
