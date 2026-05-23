package com.library.models;

public class PhysicalBook extends Book {
    public PhysicalBook(String title, String author, String isbn, int copies) {
        super(BookType.PHYSICAL, title, author, isbn, copies);
    }
}
