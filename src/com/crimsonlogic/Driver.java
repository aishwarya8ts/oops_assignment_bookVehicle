package com.crimsonlogic;

class Driver {

    private String driverName;
    private String phoneNumber;
    private Vehicle vehicle;

    public Driver(String driverName, String phoneNumber, Vehicle vehicle) {

        this.driverName = driverName;
        this.phoneNumber = phoneNumber;
        this.vehicle = vehicle;

    }

    public void acceptRide() {

        System.out.println(driverName + " accepted the ride.");

    }

    public void rejectRide() {

        System.out.println(driverName + " rejected the ride.");

    }

    public void driverDetails() {

        System.out.println("Driver Name : " + driverName);
        System.out.println("Phone Number : " + phoneNumber);
        System.out.println("Vehicle Number : " + vehicle.getVehicleNumber());

    }
}