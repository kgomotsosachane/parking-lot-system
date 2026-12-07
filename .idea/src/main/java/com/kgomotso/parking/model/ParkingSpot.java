package com.kgomotso.parking.model;

public class ParkingSpot {

    private final String id;
    private final SpotSize size;
    private boolean occupied;

    public ParkingSpot(String id, SpotSize size) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Spot id must not be blank");
        }
        if (size == null) {
            throw new IllegalArgumentException("Spot size must not be null");
        }
        this.id = id;
        this.size = size;
    }

    public String getId() {
        return id;
    }

    public SpotSize getSize() {
        return size;
    }

    public boolean isOccupied() {
        return occupied;
    }

//  A spot fits a vehicle if it is free and at least as big as the vehicle needs.
    public boolean canFit(Vehicle vehicle) {
        return !occupied
                && size.compareTo(vehicle.getType().getRequiredSize()) >= 0;
    }

    public void occupy() {
        if (occupied) {
            throw new IllegalStateException("Spot " + id + " is already occupied");
        }
        occupied = true;
    }

    public void vacate() {
        if (!occupied) {
            throw new IllegalStateException("Spot " + id + " is already free");
        }
        occupied = false;
    }
}
