package com.library.decorator;

import com.library.models.Book;

/**
 * Premium users get 10 extra borrowing days.
 */
public class PremiumBookDecorator extends BookDecorator {
    public PremiumBookDecorator(Book wrapped) {
        super(wrapped);
    }

    @Override
    public int getBorrowDurationDays() {
        return wrapped.getBorrowDurationDays() + 10;
    }
}

