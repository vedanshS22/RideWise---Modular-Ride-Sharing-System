package com.ridewise.strategy.fare;

import com.ridewise.model.Ride;

import java.time.LocalTime;

public class PeakHourFareStrategy implements FareStrategy {
    private final FareStrategy baseStrategy;
    private final double surgeMultiplier;
    private final LocalTime peakStart;
    private final LocalTime peakEnd;

    public PeakHourFareStrategy(FareStrategy baseStrategy, double surgeMultiplier, LocalTime peakStart, LocalTime peakEnd) {
        this.baseStrategy = baseStrategy;
        this.surgeMultiplier = surgeMultiplier;
        this.peakStart = peakStart;
        this.peakEnd = peakEnd;
    }

    @Override
    public double calculateFare(Ride ride) {
        double fare = baseStrategy.calculateFare(ride);
        LocalTime now = LocalTime.now();
        boolean isPeak = !now.isBefore(peakStart) && !now.isAfter(peakEnd);
        return isPeak ? fare * surgeMultiplier : fare;
    }
}
