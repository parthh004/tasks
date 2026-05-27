package com.tss.task_25.paymentSystem;

public class CreditCardPayment extends Payment {
    public CreditCardPayment(int amount) {
        super(amount);
    }

    public void makePayment() {
        System.out.println("Made payment of " + super.getAmount() + " through Credit Card." );
    }
}
