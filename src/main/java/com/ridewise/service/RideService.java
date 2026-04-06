package com.ridewise.service;

import com.ridewise.model.Driver;
import com.ridewise.model.FareReceipt;
import com.ridewise.model.Ride;
import com.ridewise.model.RideStatus;
import com.ridewise.model.Rider;
import com.ridewise.service.contract.IDriverService;
import com.ridewise.service.contract.IRideService;
import com.ridewise.strategy.fare.FareStrategy;
import com.ridewise.strategy.matching.RideMatchingStrategy;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * SRP: orchestrates ride workflow only.
 * DIP: depends on interfaces/strategies, not concrete implementations.
 */
public class RideService implements IRideService {
    private final IDriverService driverService;
    private final RideMatchingStrategy matchingStrategy;
    private final FareStrategy fareStrategy;
    private final Map<String, Ride> rides = new LinkedHashMap<>();
    private final Map<String, FareReceipt> fareReceipts = new LinkedHashMap<>();

    // Strategy Pattern + DIP enables OCP extension points.
    public RideService(IDriverService driverService, RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {
        this.driverService = driverService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    @Override
    public Ride requestRide(Rider rider, double distance) {
        String rideId = "RI-" + UUID.randomUUID().toString().substring(0, 8);
        Ride ride = new Ride(rideId, rider, distance);
        rides.put(ride.getId(), ride);

        // SRP + OCP: matching delegated to pluggable strategy.
        Driver assignedDriver = matchingStrategy.findDriver(rider, driverService.getAvailableDrivers());
        if (assignedDriver != null) {
            assignDriverToRide(ride, assignedDriver);
        } else {
            ride.setStatus(RideStatus.CANCELLED);
        }
        return ride;
    }

    // DRY: single place for assignment behavior reused by request flow.
    private void assignDriverToRide(Ride ride, Driver driver) {
        ride.setDriver(driver);
        ride.setStatus(RideStatus.ASSIGNED);
        driver.setAvailable(false);
        driver.incrementAssignedRideCount();
    }

    @Override
    public FareReceipt completeRide(String rideId) {
        Ride ride = rides.get(rideId);
        if (ride == null) {
            throw new IllegalArgumentException("Ride not found for id: " + rideId);
        }
        if (ride.getStatus() != RideStatus.ASSIGNED) {
            throw new IllegalStateException("Only ASSIGNED rides can be completed.");
        }

        ride.setStatus(RideStatus.COMPLETED);
        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driver.setCurrentLocation(ride.getRider().getLocation());

        // OCP: pricing logic is replaceable through FareStrategy implementation.
        double amount = fareStrategy.calculateFare(ride);
        FareReceipt receipt = new FareReceipt(ride.getId(), amount);
        fareReceipts.put(rideId, receipt);
        return receipt;
    }

    @Override
    public Optional<Ride> getRideById(String rideId) {
        return Optional.ofNullable(rides.get(rideId));
    }

    @Override
    public List<Ride> getAllRides() {
        return new ArrayList<>(rides.values());
    }

    @Override
    public Optional<FareReceipt> getFareReceipt(String rideId) {
        return Optional.ofNullable(fareReceipts.get(rideId));
    }
}
