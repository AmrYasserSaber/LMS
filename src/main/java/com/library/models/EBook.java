package com.library.models;

import java.util.Objects;

public class EBook extends Book {
    private String content;

    public EBook(String title, String author, String isbn, String content) {
        super(BookType.EBOOK, title, author, isbn, 1);
        this.content = Objects.requireNonNull(content, "content");
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = Objects.requireNonNull(content, "content");
    }
}
