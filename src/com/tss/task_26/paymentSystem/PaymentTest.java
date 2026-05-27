package com.tss.task_26.paymentSystem;

import java.util.Scanner;

public class PaymentTest {
    public static void main(String[] args) {
        int noOfPayments = 0;
        Payment[] payments;
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many payments you want to make? ");
        noOfPayments = scanner.nextInt();
        payments = new Payment[noOfPayments];

        for (int i = 0; i < noOfPayments; i++) {
            int amount = 0;
            System.out.print("Enter the amount of the payment you want to make: ");
            amount = scanner.nextInt();
            int choice;
            while (true) {
                System.out.println("""
                        What type of payment you want to make?
                        1. UPI
                        2. CreditCard
                        3. NetBanking""");
                System.out.print("Your choice: ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();

                    switch (choice) {
                        case 1:
                            payments[i] = new UPIPayment(amount);
                            break;

                        case 2:
                            payments[i] = new CreditCardPayment(amount);
                            break;

                        case 3:
                            payments[i] = new NetBankingPayment(amount);
                            break;

                        default:
                            System.out.println("Invalid choice! Choose 1, 2, or 3.");
                            continue;
                    }
                    break;
                } else {
                    System.out.println("Invalid input! Enter a number.");
                    scanner.next();
                }
            }
        }

        for (Payment payment : payments) {
            payment.makePayment();
        }

//        System.out.println(UPIPayment.getCountOfInstance());
//        System.out.println(CreditCardPayment.getCountOfInstance());
//        System.out.println(NetBankingPayment.getCountOfInstance());

        System.out.println("Total payments done are " + (UPIPayment.getCountOfInstance() +
                NetBankingPayment.getCountOfInstance() + CreditCardPayment.getCountOfInstance()));
    }
}
