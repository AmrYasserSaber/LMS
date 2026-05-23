package com.library.services.inventory;

import com.library.models.Book;
import com.library.repositories.BookRepository;

public interface InventoryPolicy {
    boolean isAvailable(Book book, BookRepository bookRepository);

    void decrement(Book book, BookRepository bookRepository);

    void increment(Book book, BookRepository bookRepository);
}

