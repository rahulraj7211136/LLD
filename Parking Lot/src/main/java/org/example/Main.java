package org.example;

import org.example.Vehicle.Bike;
import org.example.Vehicle.Car;
import org.example.costStratergy.HourlyBased;
import org.example.costStratergy.OneTime;

public class Main {
    public static void main(String[] args) {
        ParkingManager parkingManager = new ParkingManager();
        Spot spot1 = parkingManager.bookSpot(1, new Bike("123", new HourlyBased()));
        System.out.println(spot1.vehicle.cost());
        parkingManager.release(1, spot1.spotId);
        Spot spot2 = parkingManager.bookSpot(1, new Bike("123", new OneTime()));
        System.out.println(spot2.vehicle.cost());
//        parkingManager.release(1, spot2.spotId);
        Spot spot3 = parkingManager.bookSpot(1, new Bike("123", new HourlyBased()));
        System.out.println(spot3.vehicle.cost());
        Spot spot4 = parkingManager.bookSpot(1, new Bike("123", new OneTime()));
        System.out.println(spot4);
        Spot spot5 = parkingManager.bookSpot(1, new Car("123", new HourlyBased()));
        System.out.println(spot5.vehicle.cost());
        Spot spot6 = parkingManager.bookSpot(1, new Car("123", new OneTime()));
        System.out.println(spot6);
    }
}