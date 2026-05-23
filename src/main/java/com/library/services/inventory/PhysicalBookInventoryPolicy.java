package com.library.services.inventory;

import com.library.models.Book;
import com.library.repositories.BookRepository;

public class PhysicalBookInventoryPolicy implements InventoryPolicy {
    @Override
    public boolean isAvailable(Book book, BookRepository bookRepository) {
        return book.getAvailableCopies() > 0;
    }

    @Override
    public void decrement(Book book, BookRepository bookRepository) {
        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("No copies available");
        }
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);
    }

    @Override
    public void increment(Book book, BookRepository bookRepository) {
        if (book.getAvailableCopies() >= book.getTotalCopies()) {
            return;
        }
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);
    }
}

