package com.parkinglot.models;

import com.parkinglot.constants.TicketStatus;
import java.time.LocalDateTime;

/**
 * Represents a parking ticket issued to a vehicle.
 * This is a core model that links all other pieces of information.
 */
public class ParkingTicket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime; // Null until the vehicle leaves
    private double billAmount;
    private TicketStatus status;

    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
        this.status = TicketStatus.ACTIVE;
    }

    // --- Getters ---
    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getParkingSpot() { return parkingSpot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getBillAmount() { return billAmount; }
    public TicketStatus getStatus() { return status; }

    // --- Setters (used by the billing system) ---
    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }
}
