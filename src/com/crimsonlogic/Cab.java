package com.crimsonlogic;

class Cab extends Vehicle implements Chargeable {
    public Cab(String vehicleNumber) {
        super(vehicleNumber);
    }
    @Override
    void startRide() {
        System.out.println("Cab ride started.");
    }
    @Override
    void stopRide() {
        System.out.println("Cab ride ended.");
    }
    @Override
    public void chargeBattery() {
        System.out.println("Cab battery charging...");
    }
}
