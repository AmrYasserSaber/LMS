package com.library.repositories;

import com.library.models.Book;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BookRepository {
    private final Map<String, Book> booksById = new LinkedHashMap<>();

    public Book save(Book book) {
        booksById.put(book.getId(), book);
        return book;
    }

    public Optional<Book> findById(String id) {
        return Optional.ofNullable(booksById.get(id));
    }

    public List<Book> findAll() {
        return new ArrayList<>(booksById.values());
    }
}

