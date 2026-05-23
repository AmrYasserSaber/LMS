package com.library.services.inventory;

import com.library.models.Book;
import com.library.repositories.BookRepository;

/**
 * EBooks are treated as unlimited availability for borrowing.
 */
public class EBookInventoryPolicy implements InventoryPolicy {
    @Override
    public boolean isAvailable(Book book, BookRepository bookRepository) {
        return true;
    }

    @Override
    public void decrement(Book book, BookRepository bookRepository) {
        // no-op
    }

    @Override
    public void increment(Book book, BookRepository bookRepository) {
        // no-op
    }
}

