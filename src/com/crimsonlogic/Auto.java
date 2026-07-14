package com.crimsonlogic;

class Auto extends Vehicle {
    public Auto(String vehicleNumber) {
        super(vehicleNumber);
    }
    @Override
    void startRide() {
        System.out.println("Auto ride started.");
    }
    @Override
    void stopRide() {
        System.out.println("Auto ride ended.");
    }
}