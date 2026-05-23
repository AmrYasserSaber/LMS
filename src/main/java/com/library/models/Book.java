package com.library.models;

import java.util.Objects;
import java.util.UUID;

public abstract class Book {
    private final String id;
    private final BookType type;

    private String title;
    private String author;
    private String isbn;

    private int totalCopies;
    private int availableCopies;

    protected Book(BookType type, String title, String author, String isbn, int totalCopies) {
        this(UUID.randomUUID().toString(), type, title, author, isbn, totalCopies);
    }

    protected Book(String id, BookType type, String title, String author, String isbn, int totalCopies) {
        this.id = Objects.requireNonNull(id, "id");
        this.type = Objects.requireNonNull(type, "type");
        this.title = Objects.requireNonNull(title, "title");
        this.author = Objects.requireNonNull(author, "author");
        this.isbn = Objects.requireNonNull(isbn, "isbn");
        setTotalCopies(totalCopies);
        this.availableCopies = totalCopies;
    }

    public String getId() {
        return id;
    }

    public BookType getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = Objects.requireNonNull(title, "title");
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = Objects.requireNonNull(author, "author");
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = Objects.requireNonNull(isbn, "isbn");
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        if (totalCopies < 0) {
            throw new IllegalArgumentException("totalCopies must be >= 0");
        }
        this.totalCopies = totalCopies;
        if (availableCopies > totalCopies) {
            availableCopies = totalCopies;
        }
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        if (availableCopies < 0 || availableCopies > totalCopies) {
            throw new IllegalArgumentException("availableCopies must be between 0 and totalCopies");
        }
        this.availableCopies = availableCopies;
    }

    public int getBorrowDurationDays() {
        return 14;
    }

    @Override
    public String toString() {
        return title + " (" + type + ")";
    }
}
