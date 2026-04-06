package com.ridewise.service.contract;

import com.ridewise.model.FareReceipt;
import com.ridewise.model.Ride;
import com.ridewise.model.Rider;

import java.util.List;
import java.util.Optional;

/**
 * SRP: ride orchestration operations only.
 */
public interface IRideService {
    Ride requestRide(Rider rider, double distance);

    FareReceipt completeRide(String rideId);

    Optional<Ride> getRideById(String rideId);

    List<Ride> getAllRides();

    Optional<FareReceipt> getFareReceipt(String rideId);
}
