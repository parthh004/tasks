package com.tss.task_26.notificationSystem;

import com.tss.task_26.paymentSystem.Payment;

import java.util.Scanner;

public class NotificationTest {
    public static void main(String[] args) {
        int noOfNotification = 0;
        Notification[] notifications;
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many notifications you want to send? ");
        noOfNotification = scanner.nextInt();
        notifications = new Notification[noOfNotification];

        System.out.println("--------------------------------------------");
        for (int i = 0; i < noOfNotification; i++) {
            int choice;
            while (true) {
                System.out.println("""
                        What type of Notification you want to send?
                        1. Email
                        2. SMS
                        3. Push Notification""");
                System.out.print("Your choice: ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();

                    switch (choice) {
                        case 1:
                            notifications[i] = new EmailNotification();
                            break;

                        case 2:
                            notifications[i] = new SMSNotification();
                            break;

                        case 3:
                            notifications[i] = new PushNotification();
                            break;

                        default:
                            System.out.println("Invalid choice! Choose 1, 2, or 3.");
                            continue;
                    }
                    System.out.println("--------------------------------------------");
                    break;
                } else {
                    System.out.println("Invalid input! Enter a number.");
                    scanner.next();
                    System.out.println("--------------------------------------------");
                }
            }
        }

        for (Notification payment : notifications) {
            payment.sendNotification();
        }
        System.out.println("--------------------------------------------");
        System.out.println("Total Notification sent " + (EmailNotification.getCountOfInstance() +
                PushNotification.getCountOfInstance() + SMSNotification.getCountOfInstance()));
    }
}
