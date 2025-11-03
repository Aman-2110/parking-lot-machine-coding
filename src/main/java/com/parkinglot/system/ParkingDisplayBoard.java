package com.parkinglot.system;

import com.parkinglot.constants.ParkingSpotType;
import java.util.EnumMap;
import java.util.Map;

/**
 * Represents the display board (the Observer).
 * Now in its own file and package.
 */
public class ParkingDisplayBoard {
    private String displayId;
    private Map<ParkingSpotType, Integer> spotCounts;

    public ParkingDisplayBoard(String displayId) {
        this.displayId = displayId;
        this.spotCounts = new EnumMap<>(ParkingSpotType.class);
        for (ParkingSpotType type : ParkingSpotType.values()) {
            this.spotCounts.put(type, 0);
        }
        System.out.printf("Display Board %s initialized.%n", this.displayId);
    }

    /**
     * The "update" method called by the subject (ParkingFloor).
     */
    public void updateSpotCount(ParkingSpotType spotType, int count) {
        this.spotCounts.put(spotType, count);
        System.out.printf("--- Display %s UPDATE ---%n", this.displayId);
        showDisplay();
        System.out.println("--------------------------------------");
    }

    public void showDisplay() {
        System.out.printf("Display: %s%n", this.displayId);
        for (Map.Entry<ParkingSpotType, Integer> entry : this.spotCounts.entrySet()) {
            System.out.printf("  %s: %d available%n", entry.getKey(), entry.getValue());
        }
    }
}
