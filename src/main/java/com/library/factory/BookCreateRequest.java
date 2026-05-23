package com.library.factory;

import com.library.models.BookType;

public record BookCreateRequest(
        BookType type,
        String title,
        String author,
        String isbn,
        int copies,
        String content
) {}

