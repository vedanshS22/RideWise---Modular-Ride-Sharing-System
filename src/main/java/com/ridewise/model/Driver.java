package com.ridewise.model;

import java.util.Objects;

public class Driver {
    private final String id;
    private final String name;
    private double currentLocation;
    private boolean available;
    private final VehicleType vehicleType;
    private int assignedRideCount;

    public Driver(String id, String name, double currentLocation, VehicleType vehicleType) {
        this.id = Objects.requireNonNull(id, "driver id cannot be null");
        this.name = Objects.requireNonNull(name, "driver name cannot be null");
        this.currentLocation = currentLocation;
        this.vehicleType = Objects.requireNonNull(vehicleType, "vehicle type cannot be null");
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(double currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public int getAssignedRideCount() {
        return assignedRideCount;
    }

    public void incrementAssignedRideCount() {
        assignedRideCount++;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", currentLocation=" + currentLocation +
                ", available=" + available +
                ", vehicleType=" + vehicleType +
                ", assignedRideCount=" + assignedRideCount +
                '}';
    }
}
