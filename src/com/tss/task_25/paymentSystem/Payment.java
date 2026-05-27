package com.tss.task_25.paymentSystem;

public abstract class Payment {
    private int amount;
    public static int countOfInstance = 0;
    {
        countOfInstance++;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Payment(int amount) {
        this.amount = amount;
    }

    public abstract void makePayment();
}
