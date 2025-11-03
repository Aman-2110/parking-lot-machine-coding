package com.parkinglot.system;

import com.parkinglot.constants.ParkingSpotType;
import com.parkinglot.constants.VehicleType;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test for the ParkingLot system.
 * This tests the main park and vacate logic.
 *
 * NOTE: We cannot test the *true* singleton behavior across different test runs,
 * but we can test the logic of the singleton instance we get.
 */
class ParkingLotTest {

    private ParkingLot parkingLot;
    private Vehicle car;
    private Vehicle motorcycle;

    @BeforeEach
    void setUp() {
        // Get the singleton instance
        // Note: This instance might be shared across test classes,
        // so a real-world test would need a @DirtiesContext or reset method.
        // For this LLD, we assume it's fresh or we're testing its state.
        parkingLot = ParkingLot.getInstance("Test Lot");
        
        // Add a floor and spots for testing
        ParkingFloor testFloor = new ParkingFloor("TestFloor");
        testFloor.addParkingSpot(new ParkingSpot("TF-C1", ParkingSpotType.COMPACT));
        testFloor.addParkingSpot(new ParkingSpot("TF-R1", ParkingSpotType.REGULAR));
        parkingLot.addFloor(testFloor);

        // Create vehicles
        car = new Vehicle("CAR-001", VehicleType.CAR);
        motorcycle = new Vehicle("MOTO-001", VehicleType.MOTORCYCLE);
    }

    @Test
    @DisplayName("Test parking a car successfully")
    void testParkVehicleSuccess() {
        ParkingSpot spot = parkingLot.parkVehicle(car);
        
        assertNotNull(spot, "A valid spot should be returned");
        assertEquals("TF-R1", spot.getSpotId(), "Car should park in the regular spot");
        assertEquals(car, spot.getVehicle(), "Spot should contain the parked car");
    }

    @Test
    @DisplayName("Test parking failure when lot is full")
    void testParkVehicleFailureFull() {
        // Park the first car
        parkingLot.parkVehicle(car);
        
        // Create a second car
        Vehicle car2 = new Vehicle("CAR-002", VehicleType.CAR);
        
        // Try to park the second car (no regular spots left)
        ParkingSpot spot = parkingLot.parkVehicle(car2);
        
        assertNull(spot, "No spot should be returned as the lot is full for cars");
    }

    @Test
    @DisplayName("Test vacating a vehicle")
    void testVacateVehicle() {
        // Park the car first
        ParkingSpot parkedSpot = parkingLot.parkVehicle(car);
        assertNotNull(parkedSpot, "Vehicle must be parked to be vacated");
        
        // Vacate the car
        Vehicle vacatedVehicle = parkingLot.vacateVehicle(car.getLicensePlate());
        
        assertNotNull(vacatedVehicle, "A vehicle should be returned");
        assertEquals(car.getLicensePlate(), vacatedVehicle.getLicensePlate(), "The correct vehicle should be vacated");
        assertEquals(ParkingSpotType.REGULAR, parkedSpot.getSpotType(), "Spot type should be regular");
        // We can't easily test the bill amount here without mocking time,
        // but we know the billing logic is tested in BillingStrategyTest.
    }
    
    @Test
    @DisplayName("Test motorcycle parking in compact spot")
    void testMotorcycleParkInCompact() {
        ParkingSpot spot = parkingLot.parkVehicle(motorcycle);
        
        assertNotNull(spot, "A valid spot should be returned for the motorcycle");
        assertEquals("TF-C1", spot.getSpotId(), "Motorcycle should park in the compact spot");
    }
}
