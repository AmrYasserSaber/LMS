package com.library.decorator;

import com.library.models.Book;

/**
 * Decorator base for extending Book behavior without modifying the Book class.
 */
public abstract class BookDecorator extends Book {
    protected final Book wrapped;

    protected BookDecorator(Book wrapped) {
        super(wrapped.getId(), wrapped.getType(), wrapped.getTitle(), wrapped.getAuthor(), wrapped.getIsbn(), wrapped.getTotalCopies());
        this.wrapped = wrapped;
        setAvailableCopies(wrapped.getAvailableCopies());
    }

    @Override
    public int getBorrowDurationDays() {
        return wrapped.getBorrowDurationDays();
    }
}

