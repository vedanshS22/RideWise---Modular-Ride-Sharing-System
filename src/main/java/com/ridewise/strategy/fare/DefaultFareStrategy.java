package com.ridewise.strategy.fare;

import com.ridewise.model.Ride;

public class DefaultFareStrategy implements FareStrategy {
    private final double baseFare;
    private final double perKmRate;

    public DefaultFareStrategy(double baseFare, double perKmRate) {
        this.baseFare = baseFare;
        this.perKmRate = perKmRate;
    }

    @Override
    public double calculateFare(Ride ride) {
        return baseFare + (ride.getDistance() * perKmRate);
    }
}
