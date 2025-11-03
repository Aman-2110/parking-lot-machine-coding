package com.parkinglot.models;

import com.parkinglot.constants.ParkingSpotStatus;
import com.parkinglot.constants.ParkingSpotType;

/**
 * Represents a single parking spot.
 * Contains logic for managing its own state.
 */
public class ParkingSpot {
    private String spotId;
    private ParkingSpotType spotType;
    private ParkingSpotStatus status;
    private Vehicle vehicle; // null if available

    public ParkingSpot(String spotId, ParkingSpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.status = ParkingSpotStatus.AVAILABLE;
        this.vehicle = null;
    }

    // --- Getters ---
    public String getSpotId() { return spotId; }
    public ParkingSpotType getSpotType() { return spotType; }
    public ParkingSpotStatus getStatus() { return status; }
    public Vehicle getVehicle() { return vehicle; }

    /**
     * Checks if a vehicle can park in this spot.
     */
    public boolean canPark(Vehicle vehicle) {
        if (this.status == ParkingSpotStatus.OCCUPIED) {
            return false;
        }

        switch (vehicle.getVehicleType()) {
            case MOTORCYCLE:
                return this.spotType == ParkingSpotType.COMPACT ||
                       this.spotType == ParkingSpotType.REGULAR ||
                       this.spotType == ParkingSpotType.LARGE;
            case CAR:
                return this.spotType == ParkingSpotType.REGULAR ||
                       this.spotType == ParkingSpotType.LARGE;
            case TRUCK:
                return this.spotType == ParkingSpotType.LARGE;
            default:
                return false;
        }
    }

    /**
     * Parks the vehicle in this spot.
     * Returns true on success, false on failure.
     */
    public boolean parkVehicle(Vehicle vehicle) {
        if (canPark(vehicle)) {
            this.status = ParkingSpotStatus.OCCUPIED;
            this.vehicle = vehicle;
            System.out.printf("Vehicle %s parked in spot %s.%n", vehicle.getLicensePlate(), this.spotId);
            return true;
        }
        System.out.printf("Failed to park %s in spot %s.%n", vehicle.getLicensePlate(), this.spotId);
        return false;
    }

    /**
     * Vacates the spot and returns the vehicle that was parked.
     */
    public Vehicle vacateSpot() {
        if (this.status == ParkingSpotStatus.AVAILABLE) {
            System.out.printf("Spot %s is already empty.%n", this.spotId);
            return null;
        }

        Vehicle parkedVehicle = this.vehicle;
        this.status = ParkingSpotStatus.AVAILABLE;
        this.vehicle = null;
        System.out.printf("Vehicle %s vacated spot %s.%n", parkedVehicle.getLicensePlate(), this.spotId);
        return parkedVehicle;
    }
}
