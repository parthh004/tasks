package com.tss.task_26.paymentSystem;

public class UPIPayment implements Payment {
    private double amount;
    private double platformCharges = 5;
    private static int countOfInstance = 0;
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public static int getCountOfInstance() {
        return countOfInstance;
    }

    public UPIPayment(double amount) {
        countOfInstance++;
        this.amount = amount;
    }

    @Override
    public void makePayment() {
        System.out.println("Made payment of " + (getAmount() + platformCharges) + " platform charges inc(" + platformCharges + ")" + " through UPI." );
    }
}