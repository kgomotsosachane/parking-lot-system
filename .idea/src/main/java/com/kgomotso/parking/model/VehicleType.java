package com.kgomotso.parking.model;

public enum VehicleType {

    private final SpotSize requiredSize;

    MOTORBIKE(SpotSize.SMALL),
    CAR(SpotSize.MEDIUM),
    TRUCK(SpotSize.LARGE);

    VehicleType(SpotSize requiredSize) {
        this.requiredSize = requiredSize;
    }

    public SpotSize getRequiredSize() {
        return requiredSize;
    }
}
