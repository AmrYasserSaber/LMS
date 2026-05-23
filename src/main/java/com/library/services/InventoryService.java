package com.library.services;

import com.library.models.Book;
import com.library.models.BookType;
import com.library.repositories.BookRepository;
import com.library.services.inventory.EBookInventoryPolicy;
import com.library.services.inventory.InventoryPolicy;
import com.library.services.inventory.PhysicalBookInventoryPolicy;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public class InventoryService {
    private final BookRepository bookRepository;
    private final Map<BookType, InventoryPolicy> policies;

    public InventoryService(BookRepository bookRepository) {
        this(bookRepository, defaultPolicies());
    }

    public InventoryService(BookRepository bookRepository, Map<BookType, InventoryPolicy> policies) {
        this.bookRepository = Objects.requireNonNull(bookRepository, "bookRepository");
        this.policies = new EnumMap<>(Objects.requireNonNull(policies, "policies"));
    }

    public boolean isAvailable(String bookId) {
        Book book = bookRepository.findById(bookId).orElse(null);
        if (book == null) return false;
        return policyFor(book).isAvailable(book, bookRepository);
    }

    public void decrement(String bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));
        policyFor(book).decrement(book, bookRepository);
    }

    public void increment(String bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));
        policyFor(book).increment(book, bookRepository);
    }

    private InventoryPolicy policyFor(Book book) {
        InventoryPolicy policy = policies.get(book.getType());
        if (policy == null) {
            throw new IllegalStateException("No inventory policy registered for: " + book.getType());
        }
        return policy;
    }

    private static Map<BookType, InventoryPolicy> defaultPolicies() {
        EnumMap<BookType, InventoryPolicy> map = new EnumMap<>(BookType.class);
        map.put(BookType.EBOOK, new EBookInventoryPolicy());
        map.put(BookType.PHYSICAL, new PhysicalBookInventoryPolicy());
        return map;
    }
}
