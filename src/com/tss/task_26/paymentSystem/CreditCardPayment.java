package com.tss.task_26.paymentSystem;

public class CreditCardPayment implements Payment {
    private double amount;
    private static int countOfInstance = 0;
    private double platformCharges = 25;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public static int getCountOfInstance() {
        return countOfInstance;
    }

    public CreditCardPayment(double amount) {
        this.amount = amount;
        countOfInstance++;
    }

    public double getPlatformCharges() {
        return platformCharges;
    }

    public void setPlatformCharges(double platformCharges) {
        this.platformCharges = platformCharges;
    }

    @Override
    public void makePayment() {
        System.out.println("Made payment of " + (getAmount() + platformCharges) + " platform charges inc(" + platformCharges + ")" + " through Credit Card.");
    }
}
