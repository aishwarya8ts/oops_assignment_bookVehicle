package com.crimsonlogic;

class Customer {
    private String customerName;
    private String phoneNumber;
    private Vehicle vehicle;
    private PaymentGateway paymentGateway;
    public Customer(String customerName, String phoneNumber) {
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }
    public void selectVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        System.out.println(customerName + " selected " + vehicle.getClass().getSimpleName());
    }
    public void bookRide() {
        System.out.println(customerName + " booked the ride.");
        vehicle.startRide();
    }
    public void endRide() {
        vehicle.stopRide();
    }
    public void selectPayment(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
        System.out.println("Payment Method Selected : " + paymentGateway.getClass().getSimpleName());
    }
    public void pay(double amount) {
        paymentGateway.pay(amount);
    }
    public void customerDetails() {
        System.out.println("Customer Name : " + customerName);
        System.out.println("Phone Number : " + phoneNumber);
    }
}