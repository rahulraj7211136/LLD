package org.example;

import org.example.Vehicle.Vehicle;

public class Spot {
    int spotId;
    VehicleType vehicleType;

    Vehicle vehicle;
    boolean isEmpty;

    Spot(int spotId, VehicleType vehicleType) {
        this.isEmpty = true;
        this.spotId = spotId;
        this.vehicleType = vehicleType;
        this.vehicle = null;
    }

    public boolean checkEmptySlots() {
        if(!this.isEmpty) {
            System.out.println("Slot Already Booked");
            return false;
        }
        return true;
    }
    public void book(Vehicle vehicle) {
        if(!this.checkEmptySlots()) {
            return;
        }
        this.vehicle = vehicle;
        this.isEmpty = false;
    }

    public void release() {
        this.isEmpty = true;
        this.vehicle = null;
    }
}
