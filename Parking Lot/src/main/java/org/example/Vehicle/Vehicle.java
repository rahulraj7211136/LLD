package org.example.Vehicle;

import org.example.VehicleType;
import org.example.costStratergy.CostComputing;

public abstract class Vehicle {
    private VehicleType vehicleType;
    private String vehicleNumber;

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public CostComputing getCostComputing() {
        return costComputing;
    }

    public int cost() {
        return this.costComputing.cost();
    }

    public void setCostComputing(CostComputing costComputing) {
        this.costComputing = costComputing;
    }

    private CostComputing costComputing;

    public Vehicle(VehicleType vehicleType, String vehicleNumber, CostComputing computing) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.costComputing = computing;
    }

}
