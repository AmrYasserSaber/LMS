package com.library.models;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class BorrowRecord {
    private final String id;
    private final String userId;
    private final String bookId;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public BorrowRecord(String userId, String bookId, LocalDate borrowDate, LocalDate dueDate) {
        this(UUID.randomUUID().toString(), userId, bookId, borrowDate, dueDate);
    }

    public BorrowRecord(String id, String userId, String bookId, LocalDate borrowDate, LocalDate dueDate) {
        this.id = Objects.requireNonNull(id, "id");
        this.userId = Objects.requireNonNull(userId, "userId");
        this.bookId = Objects.requireNonNull(bookId, "bookId");
        this.borrowDate = Objects.requireNonNull(borrowDate, "borrowDate");
        this.dueDate = Objects.requireNonNull(dueDate, "dueDate");
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getBookId() {
        return bookId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = Objects.requireNonNull(returnDate, "returnDate");
    }
}
