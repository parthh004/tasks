package com.tss.task_26.notificationSystem;

public class SMSNotification implements Notification {
    private static int countOfInstance = 0;

    public static int getCountOfInstance() {
        return countOfInstance;
    }

    public SMSNotification() {
        countOfInstance++;
    }

    @Override
    public void sendNotification() {
        System.out.println("SMS notification sent");
    }
}
