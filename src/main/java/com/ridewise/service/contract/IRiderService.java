package com.ridewise.service.contract;

import com.ridewise.model.Rider;

import java.util.Collection;
import java.util.Optional;

/**
 * ISP: small contract dedicated to rider use-cases.
 */
public interface IRiderService {
    Rider registerRider(String name, double location);

    Optional<Rider> getRiderById(String riderId);

    Collection<Rider> getAllRiders();
}
