package com.tss.task_25.notificationSystem;

public abstract class Notification {
    public static int countOfNotification = 0;
    {
        countOfNotification++;
    }
    public abstract void sendNotification();
}
