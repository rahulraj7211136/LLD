package org.example.Vehicle;

import org.example.VehicleType;
import org.example.costStratergy.CostComputing;

public class Car extends Vehicle{
    public Car(String vehicleNumber, CostComputing costComputing) {
        super(VehicleType.CAR, vehicleNumber, costComputing);
    }
}
