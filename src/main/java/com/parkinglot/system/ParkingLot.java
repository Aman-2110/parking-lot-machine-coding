package com.parkinglot.system;

import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;
import com.parkinglot.models.ParkingTicket;
import com.parkinglot.billing.BillingStrategy;
import com.parkinglot.billing.HourlyBillingStrategy; // Default strategy
// import com.parkinglot.billing.FlatRateBillingStrategy; // We can swap this in

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * The main class for the parking lot (Singleton Service).
 * This is the main facade for the system.
 */
public class ParkingLot {
    private static volatile ParkingLot instance;

    private String name;
    private List<ParkingFloor> floors;

    // --- NEW ---
    // Manages active tickets, keyed by license plate for quick lookup
    private Map<String, ParkingTicket> activeTickets;
    // The system responsible for calculating bills
    private BillingSystem billingSystem;
    // The CURRENTLY active billing strategy
    private BillingStrategy currentStrategy;
    // --- END NEW ---

    private ParkingLot(String name) {
        this.name = name;
        this.floors = new ArrayList<>();

        // --- NEW ---
        this.activeTickets = new HashMap<>();
        this.billingSystem = new BillingSystem();
        // We can set the default strategy here.
        // To change to flat rate, just swap this one line!
        this.currentStrategy = new HourlyBillingStrategy();
        // this.currentStrategy = new FlatRateBillingStrategy();
        System.out.printf("Billing strategy set to: %s%n", currentStrategy.getClass().getSimpleName());
        // --- END NEW ---
        
        System.out.printf("Parking Lot '%s' initialized (Singleton).%n", this.name);
    }

    public static ParkingLot getInstance(String name) {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot(name);
                }
            }
        }
        return instance;
    }

    public static ParkingLot getInstance() {
        if (instance == null) {
            return getInstance("Default Parking Lot");
        }
        return instance;
    }
    
    // --- Public method to change strategy at runtime ---
    public void setBillingStrategy(BillingStrategy strategy) {
        this.currentStrategy = strategy;
        System.out.printf("Billing strategy changed to: %s%n", strategy.getClass().getSimpleName());
    }

    public void addFloor(ParkingFloor floor) {
        this.floors.add(floor);
        System.out.printf("Added floor %s to %s.%n", floor.getFloorId(), this.name);
    }

    /**
     * UPDATED: Now also creates and stores a ParkingTicket.
     */
    public ParkingSpot parkVehicle(Vehicle vehicle) {
        System.out.printf("%nAttempting to park %s (%s)...%n", vehicle.getVehicleType(), vehicle.getLicensePlate());
        
        if (activeTickets.containsKey(vehicle.getLicensePlate())) {
            System.out.printf("Error: Vehicle %s is already parked.%n", vehicle.getLicensePlate());
            return null;
        }

        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findAvailableSpot(vehicle);
            if (spot != null) {
                if (spot.parkVehicle(vehicle)) {
                    floor.updateDisplayOnPark(spot);
                    
                    // --- NEW ---
                    // Create and issue a ticket
                    String ticketId = UUID.randomUUID().toString(); // Unique ticket ID
                    ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, spot, LocalDateTime.now());
                    activeTickets.put(vehicle.getLicensePlate(), ticket);
                    System.out.printf("Ticket issued to %s (ID: %s)%n", vehicle.getLicensePlate(), ticketId);
                    // --- END NEW ---

                    return spot;
                }
            }
        }

        System.out.printf("Sorry, no available spots for %s (%s).%n", vehicle.getVehicleType(), vehicle.getLicensePlate());
        return null;
    }

    /**
     * UPDATED: Now also processes the ticket and calculates the bill.
     */
    public Vehicle vacateVehicle(String licensePlate) {
        System.out.printf("%nAttempting to vacate vehicle %s...%n", licensePlate);

        // --- NEW ---
        // Find the active ticket
        ParkingTicket ticket = activeTickets.get(licensePlate);
        if (ticket == null) {
            System.out.printf("Error: No active ticket found for %s.%n", licensePlate);
            return null;
        }
        // --- END NEW ---

        for (ParkingFloor floor : floors) {
            // Find the spot from the ticket
            ParkingSpot spot = ticket.getParkingSpot();
            if (spot.getVehicle() != null && spot.getVehicle().getLicensePlate().equals(licensePlate)) {
                
                // Vacate the spot
                Vehicle vehicle = spot.vacateSpot();
                floor.updateDisplayOnVacate(spot);

                // --- NEW ---
                // Process the bill using the current strategy
                double bill = billingSystem.processTicket(ticket, this.currentStrategy);
                activeTickets.remove(licensePlate); // Move from active to paid (or just remove)
                System.out.printf("Vehicle %s has paid $%.2f and exited.%n", licensePlate, bill);
                // --- END NEW ---
                
                return vehicle;
            }
        }

        System.out.printf("Error: Vehicle %s not found in any spot.%n", licensePlate);
        return null;
    }
}

