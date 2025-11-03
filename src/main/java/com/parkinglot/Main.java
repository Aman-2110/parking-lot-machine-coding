package com.parkinglot;

import com.parkinglot.constants.ParkingSpotType;
import com.parkinglot.constants.VehicleType;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;
import com.parkinglot.system.ParkingFloor;
import com.parkinglot.system.ParkingLot;
// Import the new strategies to demo changing them
import com.parkinglot.billing.FlatRateBillingStrategy;
// import com.parkinglot.billing.HourlyBillingStrategy;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- Initializing Parking Lot ---");
        ParkingLot lot = ParkingLot.getInstance("Gemini Tower Parking");

        // 2. Add Floors and Spots
        ParkingFloor floor1 = new ParkingFloor("F1");
        floor1.addParkingSpot(new ParkingSpot("F1-C1", ParkingSpotType.COMPACT));
        floor1.addParkingSpot(new ParkingSpot("F1-R1", ParkingSpotType.REGULAR));
        floor1.addParkingSpot(new ParkingSpot("F1-L1", ParkingSpotType.LARGE));
        lot.addFloor(floor1);
        
        System.out.println("%n--- Initial Parking Status ---");
        floor1.getDisplayBoard().showDisplay();

        // 3. Create Vehicles
        Vehicle car1 = new Vehicle("C-01", VehicleType.CAR);
        Vehicle truck1 = new Vehicle("T-01", VehicleType.TRUCK);

        // 4. Park Vehicles
        System.out.println("%n--- Parking Vehicles (Hourly Rate) ---");
        lot.parkVehicle(car1);
        lot.parkVehicle(truck1);

        // --- NEW: SIMULATE TIME PASSING ---
        System.out.println("\n... Vehicles are parked for a while ...");
        try {
            // Sleep for 2 seconds (2000 milliseconds) to simulate time
            // This ensures the duration is not 0
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("... Time has passed ...\n");
        // --- END NEW ---

        // 5. Vacate car1 (should be charged hourly)
        lot.vacateVehicle("C-01");
        
        System.out.println("%n--- Status after C-01 leaves ---");
        floor1.getDisplayBoard().showDisplay();

        // --- NEW: DEMONSTRATE STRATEGY PATTERN ---
        System.out.println("\n--- !!! CHANGING BILLING TO FLAT RATE !!! ---");
        lot.setBillingStrategy(new FlatRateBillingStrategy());
        
        // 6. Park a new car
        Vehicle car2 = new Vehicle("C-02", VehicleType.CAR);
        lot.parkVehicle(car2); // Park car2 on F1-R1

        // 7. Vacate truck1 (will be charged flat rate)
        // Even though it stayed for 2+ seconds, it will get a flat rate
        lot.vacateVehicle("T-01"); 

        // 8. Vacate car2 (will also be charged flat rate)
        lot.vacateVehicle("C-02");
        // --- END NEW ---

        // 9. Final Status
        System.out.println("%n--- Final Parking Status ---");
        floor1.getDisplayBoard().showDisplay();
    }
}

