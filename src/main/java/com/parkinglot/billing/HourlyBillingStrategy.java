package com.parkinglot.billing;

import com.parkinglot.models.ParkingTicket;
import com.parkinglot.constants.VehicleType;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * A concrete implementation of the BillingStrategy.
 * This strategy calculates the bill based on hourly rates.
 */
public class HourlyBillingStrategy implements BillingStrategy {

    // Define hourly rates for each vehicle type
    private static final double MOTORCYCLE_RATE = 5.0;
    private static final double CAR_RATE = 10.0;
    private static final double TRUCK_RATE = 20.0;

    @Override
    public double calculateBill(ParkingTicket ticket) {
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = ticket.getExitTime();

        if (exitTime == null) {
            // This shouldn't happen if called from BillingSystem, but good to check
            System.out.println("Error: Vehicle has not exited yet.");
            return 0.0;
        }

        // Calculate duration
        Duration duration = Duration.between(entryTime, exitTime);
        // Get total minutes, and round up to the nearest hour
        long totalMinutes = duration.toMinutes();
        long hours = (long) Math.ceil(totalMinutes / 60.0);
        
        // Handle case for less than 1 hour (e.g., 0 minutes)
        if (hours == 0) {
            hours = 1; // Minimum 1 hour charge
        }

        // Get rate based on vehicle type
        double rate = getRate(ticket.getVehicle().getVehicleType());

        return hours * rate;
    }

    private double getRate(VehicleType vehicleType) {
        switch (vehicleType) {
            case MOTORCYCLE:
                return MOTORCYCLE_RATE;
            case CAR:
                return CAR_RATE;
            case TRUCK:
                return TRUCK_RATE;
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + vehicleType);
        }
    }
}
