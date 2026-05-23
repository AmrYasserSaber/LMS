package com.library.strategy;

import com.library.models.Book;
import com.library.models.User;

/**
 * Strategy for borrowing rules (limits/duration decisions), selected by user type.
 */
public interface BorrowStrategy {
    int maxActiveBorrows(User user);

    Book decorateBookIfNeeded(User user, Book book);
}

