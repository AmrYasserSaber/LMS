package com.library.services;

import com.library.exceptions.BookNotFoundException;
import com.library.models.Book;
import com.library.repositories.BookRepository;

import java.util.List;

public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book add(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> list() {
        return bookRepository.findAll();
    }

    public Book get(String id) {
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found: " + id));
    }
}

