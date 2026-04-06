package com.ridewise.model;

import java.util.Objects;

public class Rider {
    private final String id;
    private final String name;
    private double location;

    public Rider(String id, String name, double location) {
        this.id = Objects.requireNonNull(id, "rider id cannot be null");
        this.name = Objects.requireNonNull(name, "rider name cannot be null");
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLocation() {
        return location;
    }

    public void setLocation(double location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Rider{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location=" + location +
                '}';
    }
}
