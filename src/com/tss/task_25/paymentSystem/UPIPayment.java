package com.tss.task_25.paymentSystem;

public class UPIPayment extends Payment{

    public UPIPayment(int amount) {
        super(amount);
    }

    public void makePayment() {
        System.out.println("Made payment of " + super.getAmount() + " through UPI." );
    }
}
