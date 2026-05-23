package com.library.factory.creators;

import com.library.factory.BookCreateRequest;
import com.library.models.Book;
import com.library.models.PhysicalBook;

public class PhysicalBookCreator implements BookCreator {
    @Override
    public Book create(BookCreateRequest request) {
        int copies = request.copies() <= 0 ? 1 : request.copies();
        return new PhysicalBook(request.title(), request.author(), request.isbn(), copies);
    }
}

