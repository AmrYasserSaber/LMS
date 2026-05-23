package com.library.services;

import java.time.Instant;
import java.util.Objects;

public final class NotificationEvent {
    private final NotificationType type;
    private final Instant timestamp;
    private final String message;

    private final String userId;
    private final String bookId;
    private final String borrowRecordId;

    public NotificationEvent(
            NotificationType type,
            Instant timestamp,
            String message,
            String userId,
            String bookId,
            String borrowRecordId
    ) {
        this.type = Objects.requireNonNull(type, "type");
        this.timestamp = Objects.requireNonNull(timestamp, "timestamp");
        this.message = Objects.requireNonNull(message, "message");
        this.userId = userId;
        this.bookId = bookId;
        this.borrowRecordId = borrowRecordId;
    }

    public NotificationType getType() {
        return type;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public String getUserId() {
        return userId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getBorrowRecordId() {
        return borrowRecordId;
    }
}

