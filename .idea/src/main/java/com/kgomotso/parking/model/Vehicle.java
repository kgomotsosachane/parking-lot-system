package com.kgomotso.parking.model;

import java.util.Objects;

public abstract class Vehicle {

    private final String licensePlate;

    protected Vehicle(String licensePlate) {
        if (licensePlate == null || licensePlate.isBlank()) {
            throw new IllegalArgumentException("License plate must not be blank");
        }
        this.licensePlate = licensePlate.trim().toUpperCase();
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public abstract VehicleType getType();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle other)) return false;
        return licensePlate.equals(other.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(licensePlate);
    }

    @Override
    public String toString() {
        return getType() + " [" + licensePlate + "]";
    }
}
