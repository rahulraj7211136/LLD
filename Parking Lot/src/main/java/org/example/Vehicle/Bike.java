package org.example.Vehicle;

import org.example.VehicleType;
import org.example.costStratergy.CostComputing;

public class Bike extends Vehicle{
    public Bike(String vehicleNumber, CostComputing computing) {
        super(VehicleType.BIKE, vehicleNumber, computing);
    }
}
