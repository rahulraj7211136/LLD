package org.example;

import org.example.Vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class ParkingManager {
    List<Level> levels;

    ParkingManager() {
        List<Spot> spots1 = new ArrayList<>(List.of(
                new Spot(1, VehicleType.BIKE),
                new Spot(2, VehicleType.CAR),
                new Spot(3, VehicleType.BIKE),
                new Spot(4, VehicleType.BIKE),
                new Spot(5, VehicleType.TRUCK)
        ));
        Level level1 = new Level(1, spots1);
        List<Spot> spots2 = new ArrayList<>(List.of(
                new Spot(1, VehicleType.BIKE),
                new Spot(2, VehicleType.CAR),
                new Spot(3, VehicleType.CAR),
                new Spot(4, VehicleType.CAR),
                new Spot(5, VehicleType.BIKE)
        ));
        Level level2 = new Level(2, spots2);
        this.levels = new ArrayList<>(List.of(level1, level2));
    }

    private Level getLevel(int level) {
        return levels.stream()
                .filter(l -> l.levelNumber == level)
                .findFirst()
                .orElse(null);
    }

    public Spot bookSpot(int level, Vehicle vehicle) {
        Level l = getLevel(level);
        Spot spot = l.findSpot(vehicle.getVehicleType());
        if(spot == null) {
            System.out.println("No Available Slots");
            return null;
        }
        l.bookSpot(spot.spotId, vehicle);
        System.out.println("Slot booked with spot " + spot);
        return spot;
    }

    public void release(int level, int spotId) {
        Level l = getLevel(level);
        l.release(spotId);
    }

}
