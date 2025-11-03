# Parking Lot LLD

This project is a Java-based simulation of a Parking Lot system, designed as a classic Low-Level Design (LLD) and machine coding interview problem.

## Features

* **Vehicle Parking:** Supports parking Motorcycles, Cars, and Trucks
* **Spot Types:** Manages Compact, Regular, and Large parking spots
* **Real-time Display:** An observer-based display board shows available spots per floor
* **Extensible Billing:** Uses the Strategy Pattern to allow for multiple billing types (e.g., Hourly, Flat Rate)

## Design Patterns Used

* **Singleton:** `ParkingLot.java` ensures only one instance of the parking lot exists
* **Composite:** `ParkingLot -> ParkingFloor -> ParkingSpot` creates a tree-like "has-a" relationship
* **Observer:** `ParkingDisplayBoard` (Observer) watches `ParkingFloor` (Subject) for changes
* **Strategy:** `BillingStrategy` (Interface) allows for swappable billing logic (`HourlyBillingStrategy`, `FlatRateBillingStrategy`)

## Project Structure

This project uses a standard Maven directory structure:

```
parking-lot-project/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/parkinglot/
│   │   │   ├── Main.java
│   │   │   ├── billing/
│   │   │   ├── constants/
│   │   │   ├── models/
│   │   │   └── system/
│   │   └── resources/
│   └── test/
│       └── java/com/parkinglot/
```

## How to Build and Run

This project uses Apache Maven.

### Build the project
To compile, test, and package:

```bash
mvn clean package
```

### Run the simulation

```bash
java -jar target/parking-lot-system-1.0.0-SNAPSHOT.jar
```
