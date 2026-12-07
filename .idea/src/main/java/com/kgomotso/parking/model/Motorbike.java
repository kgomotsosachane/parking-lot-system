package com.kgomotso.parking.model;

public class Motorbike extends Vehicle {

    public Motorbike(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.MOTORBIKE;
    }
}