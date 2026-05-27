package com.tss.task_26.paymentSystem;

public class NetBankingPayment implements Payment {
    private double amount;
    private double platformCharges = 15;
    private static int countOfInstance = 0;

    public double getPlatformCharges() {
        return platformCharges;
    }

    public void setPlatformCharges(double platformCharges) {
        this.platformCharges = platformCharges;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;

    }

    public static int getCountOfInstance() {
        return countOfInstance;
    }

    public NetBankingPayment(double amount) {
        this.amount = amount;
        countOfInstance++;
    }

    @Override
    public void makePayment() {
        System.out.println("Made payment of " + (getAmount() + platformCharges) + " platform charges inc(" + platformCharges + ")" + " through NetBanking.");
    }
}
