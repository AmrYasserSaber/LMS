package com.library.services;

import com.library.models.Book;
import com.library.models.User;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class NotificationService {
    private final List<NotificationObserver> observers = new CopyOnWriteArrayList<>();

    public void subscribe(NotificationObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(NotificationObserver observer) {
        observers.remove(observer);
    }

    public void publish(NotificationEvent event) {
        for (NotificationObserver observer : observers) {
            observer.onNotification(event);
        }
    }

    public void notifyBorrowed(User user, Book book, String borrowRecordId) {
        publish(new NotificationEvent(
                NotificationType.BORROWED,
                Instant.now(),
                user.getName() + " borrowed " + book.getTitle(),
                user.getId(),
                book.getId(),
                borrowRecordId
        ));
    }

    public void notifyReturned(User user, Book book, String borrowRecordId) {
        publish(new NotificationEvent(
                NotificationType.RETURNED,
                Instant.now(),
                user.getName() + " returned " + book.getTitle(),
                user.getId(),
                book.getId(),
                borrowRecordId
        ));
    }
}
