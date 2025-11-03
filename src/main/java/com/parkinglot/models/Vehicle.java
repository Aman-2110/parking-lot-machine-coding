package com.parkinglot.models;

import com.parkinglot.constants.VehicleType;

/**
 * Represents a vehicle that wants to park.
 * This is a plain old Java object (POJO) or data class.
 */
public class Vehicle {
    private String licensePlate;
    private VehicleType vehicleType;

    public Vehicle(String licensePlate, VehicleType vehicleType) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
