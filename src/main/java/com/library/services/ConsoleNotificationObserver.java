package com.library.services;

public class ConsoleNotificationObserver implements NotificationObserver {
    @Override
    public void onNotification(NotificationEvent event) {
        System.out.println("NOTIFY [" + event.getType() + "]: " + event.getMessage());
    }
}

