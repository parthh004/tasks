package com.tss.task_25.paymentSystem;

public class NetBankingPayment extends Payment{
    public NetBankingPayment(int amount) {
        super(amount);
    }

    public void makePayment() {
        System.out.println("Made payment of " + super.getAmount() + " through NetBanking." );
    }
}
