package com.crimsonlogic;

abstract class Vehicle {
    protected String vehicleNumber;
    public Vehicle(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    abstract void startRide();
    abstract void stopRide();
}

