package com.library.factory.creators;

import com.library.factory.BookCreateRequest;
import com.library.models.Book;

@FunctionalInterface
public interface BookCreator {
    Book create(BookCreateRequest request);
}

