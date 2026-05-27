package com.tss.task_26.notificationSystem;

public class EmailNotification implements Notification {
    private static int countOfInstance = 0;

    public static int getCountOfInstance() {
        return countOfInstance;
    }

    public EmailNotification() {
        countOfInstance++;
    }

    @Override
    public void sendNotification() {
        System.out.println("Email notification sent");
    }
}
