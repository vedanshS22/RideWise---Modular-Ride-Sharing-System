package com.ridewise.strategy.fare;

import com.ridewise.model.Ride;

/**
 * Strategy Pattern contract for pricing logic.
 * OCP/LSP: pricing implementations are swappable and extension-friendly.
 */
public interface FareStrategy {
    double calculateFare(Ride ride);
}
