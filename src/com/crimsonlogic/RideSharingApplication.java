package com.crimsonlogic;

public class RideSharingApplication {

    public static void main(String[] args) {

        Customer customer =
                new Customer("Aishwarya", "9876543210");

        Vehicle cab =
                new Cab("KA01AB1234");

        Driver driver =
                new Driver("Rahul", "9123456789", cab);

        customer.customerDetails();

        System.out.println();

        driver.driverDetails();

        System.out.println();

        customer.selectVehicle(cab);

        driver.acceptRide();

        customer.bookRide();

        System.out.println();

        customer.selectPayment(new UPI());

        customer.pay(250);

        System.out.println();

        customer.endRide();

    }
}