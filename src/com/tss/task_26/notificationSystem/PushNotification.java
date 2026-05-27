package com.tss.task_26.notificationSystem;

public class PushNotification implements Notification {
    private static int countOfInstance = 0;

    public static int getCountOfInstance() {
        return countOfInstance;
    }

    public PushNotification() {
        countOfInstance++;
    }

    @Override
    public void sendNotification() {
        System.out.println("Push notification sent");
    }
}
