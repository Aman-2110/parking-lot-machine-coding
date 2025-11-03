package com.parkinglot.billing;

import com.parkinglot.constants.VehicleType;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.ParkingTicket;
import com.parkinglot.models.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDateTime;

/**
 * Unit tests for the BillingStrategy implementations.
 * We use JUnit 5.
 */
class BillingStrategyTest {

    private Vehicle car;
    private ParkingSpot carSpot;
    
    @BeforeEach
    void setUp() {
        // This setup runs before each @Test
        car = new Vehicle("C-TEST", VehicleType.CAR);
        carSpot = new ParkingSpot("T-R1", com.parkinglot.constants.ParkingSpotType.REGULAR);
    }

    @Test
    @DisplayName("Test HourlyBillingStrategy for 2.5 hours")
    void testHourlyBilling() {
        // 1. Arrange
        BillingStrategy strategy = new HourlyBillingStrategy();
        LocalDateTime entryTime = LocalDateTime.now().minusMinutes(150); // 2.5 hours ago
        ParkingTicket ticket = new ParkingTicket("T1", car, carSpot, entryTime);
        ticket.setExitTime(LocalDateTime.now()); // Set exit time

        // 2. Act
        // Car rate is $10/hr. 2.5 hours should round up to 3 hours.
        double expectedBill = 3 * 10.0;
        double actualBill = strategy.calculateBill(ticket);

        // 3. Assert
        assertEquals(expectedBill, actualBill, "Bill should be $30 for 2.5 hours (rounded to 3)");
    }

    @Test
    @DisplayName("Test HourlyBillingStrategy for less than 1 hour")
    void testHourlyBillingMinimumCharge() {
        // 1. Arrange
        BillingStrategy strategy = new HourlyBillingStrategy();
        LocalDateTime entryTime = LocalDateTime.now().minusMinutes(30); // 30 mins ago
        ParkingTicket ticket = new ParkingTicket("T2", car, carSpot, entryTime);
        ticket.setExitTime(LocalDateTime.now());

        // 2. Act
        // Should charge for a minimum of 1 hour.
        double expectedBill = 1 * 10.0;
        double actualBill = strategy.calculateBill(ticket);

        // 3. Assert
        assertEquals(expectedBill, actualBill, "Bill should be $10 for 30 mins (minimum 1 hour)");
    }
    
    @Test
    @DisplayName("Test FlatRateBillingStrategy")
    void testFlatRateBilling() {
        // 1. Arrange
        BillingStrategy strategy = new FlatRateBillingStrategy();
        LocalDateTime entryTime = LocalDateTime.now().minusHours(8); // 8 hours ago
        ParkingTicket ticket = new ParkingTicket("T3", car, carSpot, entryTime);
        ticket.setExitTime(LocalDateTime.now());

        // 2. Act
        // Car flat rate is $30, regardless of time.
        double expectedBill = 30.0;
        double actualBill = strategy.calculateBill(ticket);

        // 3. Assert
        assertEquals(expectedBill, actualBill, "Bill should be a flat $30");
    }
}
