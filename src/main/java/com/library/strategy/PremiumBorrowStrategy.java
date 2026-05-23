package com.library.strategy;

import com.library.decorator.PremiumBookDecorator;
import com.library.models.Book;
import com.library.models.User;

public class PremiumBorrowStrategy implements BorrowStrategy {
    @Override
    public int maxActiveBorrows(User user) {
        return 5;
    }

    @Override
    public Book decorateBookIfNeeded(User user, Book book) {
        return new PremiumBookDecorator(book);
    }
}

