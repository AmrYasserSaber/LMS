package com.library.strategy;

import com.library.models.Book;
import com.library.models.User;

public class NormalBorrowStrategy implements BorrowStrategy {
    @Override
    public int maxActiveBorrows(User user) {
        return 2;
    }

    @Override
    public Book decorateBookIfNeeded(User user, Book book) {
        return book;
    }
}

