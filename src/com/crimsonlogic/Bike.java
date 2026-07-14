package com.crimsonlogic;

class Bike extends Vehicle implements Chargeable {
    public Bike(String vehicleNumber) {
        super(vehicleNumber);
    }
    @Override
    void startRide() {
        System.out.println("Bike ride started.");
    }
    @Override
    void stopRide() {
        System.out.println("Bike ride ended.");
    }
    @Override
    public void chargeBattery() {
        System.out.println("Bike battery charging...");
    }
}