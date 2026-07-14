package com.crimsonlogic;

class Wallet implements PaymentGateway {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + "rs using Wallet.");
    }
}