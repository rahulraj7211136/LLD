package org.example;

import org.example.Vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Level {
    int levelNumber;
    List<Spot> spotsList = new ArrayList<>();

    Level(int levelNumber, List<Spot> spotsList) {
        this.spotsList = spotsList;
        this.levelNumber = levelNumber;
    }

    public void addSpot(Spot spot) {
        spotsList.add(spot);
    }

    public Spot findSpot(VehicleType vehicleType) {
        for(Spot s : spotsList) {
            if(s.isEmpty && s.vehicleType.equals(vehicleType)) {
                return s;
            }
        }
        return null;
    }

    private Spot findSlot(int spotId) {
        Optional<Spot> optionalSpot = spotsList.stream()
                .filter(sp -> sp.spotId == spotId)
                .findFirst();
        return optionalSpot.orElse(null);
    }

    public void bookSpot(int spotId, Vehicle vehicle) {
        Spot spot = findSlot(spotId);
        if(spot == null) return;
        spot.book(vehicle);
    }

    public void release(int spotId) {
        Spot spot = findSlot(spotId);
        if(spot == null) return;
        spot.release();
    }

}
