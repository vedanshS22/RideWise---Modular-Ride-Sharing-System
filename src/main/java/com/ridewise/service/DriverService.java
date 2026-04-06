package com.ridewise.service;

import com.ridewise.model.Driver;
import com.ridewise.model.VehicleType;
import com.ridewise.service.contract.IDriverService;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * SRP: handles driver lifecycle and availability management.
 */
public class DriverService implements IDriverService {
    private final Map<String, Driver> drivers = new LinkedHashMap<>();

    @Override
    public Driver registerDriver(String name, double currentLocation, VehicleType vehicleType) {
        String id = "D-" + UUID.randomUUID().toString().substring(0, 8);
        Driver driver = new Driver(id, name, currentLocation, vehicleType);
        drivers.put(id, driver);
        return driver;
    }

    @Override
    public Optional<Driver> getDriverById(String driverId) {
        return Optional.ofNullable(drivers.get(driverId));
    }

    @Override
    public void updateAvailability(String driverId, boolean availability) {
        Driver driver = drivers.get(driverId);
        if (driver == null) {
            throw new IllegalArgumentException("Driver not found for id: " + driverId);
        }
        driver.setAvailable(availability);
    }

    @Override
    public List<Driver> getAvailableDrivers() {
        List<Driver> availableDrivers = new ArrayList<>();
        for (Driver driver : drivers.values()) {
            if (driver.isAvailable()) {
                availableDrivers.add(driver);
            }
        }
        return availableDrivers;
    }

    @Override
    public Collection<Driver> getAllDrivers() {
        return drivers.values();
    }
}
