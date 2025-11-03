package com.parkinglot.billing;

import com.parkinglot.models.ParkingTicket;

/**
 * The Strategy interface.
 * Declares a method for the billing algorithm.
 */
public interface BillingStrategy {
    /**
     * Calculates the bill for a given parking ticket.
     * @param ticket The ticket containing entry/exit times and vehicle info.
     * @return The calculated bill amount.
     */
    double calculateBill(ParkingTicket ticket);
}
