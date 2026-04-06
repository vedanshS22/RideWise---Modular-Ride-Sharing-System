package com.ridewise.service.contract;

import com.ridewise.model.Driver;
import com.ridewise.model.VehicleType;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * ISP: keeps driver management API focused and cohesive.
 */
public interface IDriverService {
    Driver registerDriver(String name, double currentLocation, VehicleType vehicleType);

    Optional<Driver> getDriverById(String driverId);

    void updateAvailability(String driverId, boolean availability);

    List<Driver> getAvailableDrivers();

    Collection<Driver> getAllDrivers();
}
