package com.library.factory.creators;

import com.library.factory.BookCreateRequest;
import com.library.models.Book;
import com.library.models.EBook;

public class EBookCreator implements BookCreator {
    @Override
    public Book create(BookCreateRequest request) {
        String content = request.content() == null ? "EBook content placeholder" : request.content();
        return new EBook(request.title(), request.author(), request.isbn(), content);
    }
}

