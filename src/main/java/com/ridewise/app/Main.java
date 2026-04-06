package com.ridewise.app;

import com.ridewise.model.Driver;
import com.ridewise.model.FareReceipt;
import com.ridewise.model.Ride;
import com.ridewise.model.Rider;
import com.ridewise.model.VehicleType;
import com.ridewise.service.DriverService;
import com.ridewise.service.RideService;
import com.ridewise.service.RiderService;
import com.ridewise.service.contract.IDriverService;
import com.ridewise.service.contract.IRideService;
import com.ridewise.service.contract.IRiderService;
import com.ridewise.strategy.fare.DefaultFareStrategy;
import com.ridewise.strategy.fare.FareStrategy;
import com.ridewise.strategy.fare.PeakHourFareStrategy;
import com.ridewise.strategy.matching.NearestDriverStrategy;
import com.ridewise.strategy.matching.RideMatchingStrategy;

import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Composition root: concrete classes are created only here.
        // DIP: application flow below depends on interfaces.
        IRiderService riderService = new RiderService();
        IDriverService driverService = new DriverService();

        // Composition over inheritance: strategies are composed at runtime.
        RideMatchingStrategy matchingStrategy = new NearestDriverStrategy();
        FareStrategy fareStrategy = new PeakHourFareStrategy(
                new DefaultFareStrategy(40.0, 12.5),
                1.5,
                LocalTime.of(17, 0),
                LocalTime.of(21, 0)
        );

        IRideService rideService = new RideService(driverService, matchingStrategy, fareStrategy);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1 -> addRider(scanner, riderService);
                        case 2 -> addDriver(scanner, driverService);
                        case 3 -> viewAvailableDrivers(driverService);
                        case 4 -> requestRide(scanner, riderService, rideService);
                        case 5 -> completeRide(scanner, rideService);
                        case 6 -> viewRides(rideService);
                        case 7 -> {
                            running = false;
                            System.out.println("Exiting RideWise. Goodbye!");
                        }
                        default -> System.out.println("Invalid choice. Try again.");
                    }
                } catch (IllegalArgumentException | IllegalStateException ex) {
                    System.out.println("Operation failed: " + ex.getMessage());
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n====== RideWise Menu ======");
        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Rides");
        System.out.println("7. Exit");
    }

    private static void addRider(Scanner scanner, IRiderService riderService) {
        String name = readText(scanner, "Enter rider name: ");
        double location = readDouble(scanner, "Enter rider location (numeric): ");
        Rider rider = riderService.registerRider(name, location);
        System.out.println("Rider registered: " + rider);
    }

    private static void addDriver(Scanner scanner, IDriverService driverService) {
        String name = readText(scanner, "Enter driver name: ");
        double location = readDouble(scanner, "Enter driver location (numeric): ");
        VehicleType vehicleType = readVehicleType(scanner);
        Driver driver = driverService.registerDriver(name, location, vehicleType);
        System.out.println("Driver registered: " + driver);
    }

    private static void viewAvailableDrivers(IDriverService driverService) {
        System.out.println("--- Available Drivers ---");
        if (driverService.getAvailableDrivers().isEmpty()) {
            System.out.println("No drivers available.");
            return;
        }
        for (Driver driver : driverService.getAvailableDrivers()) {
            System.out.println(driver);
        }
    }

    private static void requestRide(Scanner scanner, IRiderService riderService, IRideService rideService) {
        String riderId = readText(scanner, "Enter rider id: ");
        double distance = readDouble(scanner, "Enter ride distance (km): ");

        Rider rider = riderService.getRiderById(riderId)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found for id: " + riderId));

        Ride ride = rideService.requestRide(rider, distance);
        if (ride.getDriver() == null) {
            System.out.println("No available driver. Ride cancelled: " + ride.getId());
            return;
        }
        System.out.println("Ride requested successfully: " + ride);
    }

    private static void completeRide(Scanner scanner, IRideService rideService) {
        String rideId = readText(scanner, "Enter ride id to complete: ");
        FareReceipt receipt = rideService.completeRide(rideId);
        System.out.println("Ride completed. Receipt: " + receipt);
    }

    private static void viewRides(IRideService rideService) {
        System.out.println("--- All Rides ---");
        if (rideService.getAllRides().isEmpty()) {
            System.out.println("No rides found.");
            return;
        }
        for (Ride ride : rideService.getAllRides()) {
            System.out.println(ride);
        }
    }

    // KISS: focused helper methods keep input parsing simple and reusable.
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid value. Please enter a numeric value.");
            }
        }
    }

    private static String readText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Value cannot be empty.");
        }
    }

    private static VehicleType readVehicleType(Scanner scanner) {
        while (true) {
            System.out.print("Enter vehicle type (BIKE/AUTO/CAR): ");
            String value = scanner.nextLine().trim().toUpperCase();
            try {
                return VehicleType.valueOf(value);
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid vehicle type. Allowed: BIKE, AUTO, CAR.");
            }
        }
    }
}
