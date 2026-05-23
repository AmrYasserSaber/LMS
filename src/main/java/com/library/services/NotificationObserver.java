package com.library.services;

@FunctionalInterface
public interface NotificationObserver {
    void onNotification(NotificationEvent event);
}

