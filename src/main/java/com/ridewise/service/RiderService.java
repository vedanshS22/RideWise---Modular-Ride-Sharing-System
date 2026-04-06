package com.ridewise.service;

import com.ridewise.model.Rider;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class RiderService {
    private final Map<String, Rider> riders = new LinkedHashMap<>();

    public Rider registerRider(String name, double location) {
        String id = "R-" + UUID.randomUUID().toString().substring(0, 8);
        Rider rider = new Rider(id, name, location);
        riders.put(id, rider);
        return rider;
    }

    public Optional<Rider> getRiderById(String riderId) {
        return Optional.ofNullable(riders.get(riderId));
    }

    public Collection<Rider> getAllRiders() {
        return riders.values();
    }
}
