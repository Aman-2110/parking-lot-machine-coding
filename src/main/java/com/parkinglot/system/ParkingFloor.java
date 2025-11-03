package com.parkinglot.system;

import com.parkinglot.constants.ParkingSpotStatus;
import com.parkinglot.constants.ParkingSpotType;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a single floor (part of the Composite Pattern).
 */
public class ParkingFloor {
    private String floorId;
    private Map<String, ParkingSpot> parkingSpots;
    private Map<ParkingSpotType, List<ParkingSpot>> spotsByType;
    private ParkingDisplayBoard displayBoard; // The observer

    public ParkingFloor(String floorId) {
        this.floorId = floorId;
        this.parkingSpots = new HashMap<>();
        this.spotsByType = new EnumMap<>(ParkingSpotType.class);
        this.displayBoard = new ParkingDisplayBoard("Floor-" + floorId + "-Display");

        for (ParkingSpotType type : ParkingSpotType.values()) {
            this.spotsByType.put(type, new ArrayList<>());
        }
    }

    // --- Getters ---
    public String getFloorId() { return floorId; }
    public ParkingDisplayBoard getDisplayBoard() { return displayBoard; }
    public Collection<ParkingSpot> getAllSpots() {
        return parkingSpots.values();
    }

    public void addParkingSpot(ParkingSpot spot) {
        if (this.parkingSpots.containsKey(spot.getSpotId())) {
            System.out.printf("Error: Spot ID %s already exists on floor %s.%n", spot.getSpotId(), this.floorId);
            return;
        }

        this.parkingSpots.put(spot.getSpotId(), spot);
        this.spotsByType.get(spot.getSpotType()).add(spot);
        System.out.printf("Added %s spot %s to floor %s.%n", spot.getSpotType(), spot.getSpotId(), this.floorId);
        
        this.displayBoard.updateSpotCount(spot.getSpotType(), getAvailableSpotsCount(spot.getSpotType()));
    }

    public int getAvailableSpotsCount(ParkingSpotType spotType) {
        return (int) this.spotsByType.get(spotType)
                .stream()
                .filter(spot -> spot.getStatus() == ParkingSpotStatus.AVAILABLE)
                .count();
    }

    /**
     * Finds the first available spot for a given vehicle.
     */
    public ParkingSpot findAvailableSpot(Vehicle vehicle) {
        List<ParkingSpotType> possibleSpotTypes = new ArrayList<>();
        
        switch (vehicle.getVehicleType()) {
            case MOTORCYCLE:
                possibleSpotTypes.add(ParkingSpotType.COMPACT);
                possibleSpotTypes.add(ParkingSpotType.REGULAR);
                possibleSpotTypes.add(ParkingSpotType.LARGE);
                break;
            case CAR:
                possibleSpotTypes.add(ParkingSpotType.REGULAR);
                possibleSpotTypes.add(ParkingSpotType.LARGE);
                break;
            case TRUCK:
                possibleSpotTypes.add(ParkingSpotType.LARGE);
                break;
        }

        for (ParkingSpotType spotType : possibleSpotTypes) {
            for (ParkingSpot spot : this.spotsByType.get(spotType)) {
                if (spot.canPark(vehicle)) {
                    return spot;
                }
            }
        }
        
        return null; // No spot found on this floor
    }

    // --- Observer Notification Methods ---
    public void updateDisplayOnPark(ParkingSpot spot) {
        int count = getAvailableSpotsCount(spot.getSpotType());
        this.displayBoard.updateSpotCount(spot.getSpotType(), count);
    }

    public void updateDisplayOnVacate(ParkingSpot spot) {
        int count = getAvailableSpotsCount(spot.getSpotType());
        this.displayBoard.updateSpotCount(spot.getSpotType(), count);
    }
}
