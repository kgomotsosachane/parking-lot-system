package com.kgomotso.parking.model;

public class Truck extends Vehicle {

    public CAR(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.CAR;
    }
}