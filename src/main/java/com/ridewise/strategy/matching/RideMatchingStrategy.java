package com.ridewise.strategy.matching;

import com.ridewise.model.Driver;
import com.ridewise.model.Rider;

import java.util.List;

/**
 * Strategy Pattern.
 * OCP/LSP: new driver-matching rules can be introduced without changing clients,
 * and each implementation is safely substitutable via this contract.
 */
public interface RideMatchingStrategy {
    Driver findDriver(Rider rider, List<Driver> drivers);
}
