package com.crimsonlogic;

class UPI implements PaymentGateway {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + "rs using UPI.");
    }
}
