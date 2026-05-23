package com.library.models;

import java.time.LocalDate;
import java.util.Objects;

public record BorrowRequest(String userId, String bookId, LocalDate requestDate) {
    public BorrowRequest(String userId, String bookId, LocalDate requestDate) {
        this.userId = Objects.requireNonNull(userId, "userId");
        this.bookId = Objects.requireNonNull(bookId, "bookId");
        this.requestDate = Objects.requireNonNull(requestDate, "requestDate");
    }
}
