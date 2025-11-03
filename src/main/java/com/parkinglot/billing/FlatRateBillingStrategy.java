package com.parkinglot.billing;

import com.parkinglot.models.ParkingTicket;

/**
 * A second concrete implementation of the BillingStrategy.
 * This strategy charges a flat rate, regardless of time.
 */
public class FlatRateBillingStrategy implements BillingStrategy {

    private static final double MOTORCYCLE_RATE = 15.0;
    private static final double CAR_RATE = 30.0;
    private static final double TRUCK_RATE = 50.0;

    @Override
    public double calculateBill(ParkingTicket ticket) {
        switch (ticket.getVehicle().getVehicleType()) {
            case MOTORCYCLE:
                return MOTORCYCLE_RATE;
            case CAR:
                return CAR_RATE;
            case TRUCK:
                return TRUCK_RATE;
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + ticket.getVehicle().getVehicleType());
        }
    }
}
