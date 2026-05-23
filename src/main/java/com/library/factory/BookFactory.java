package com.library.factory;

import com.library.factory.creators.BookCreator;
import com.library.factory.creators.EBookCreator;
import com.library.factory.creators.PhysicalBookCreator;
import com.library.models.Book;
import com.library.models.BookType;

import java.util.EnumMap;
import java.util.Map;

/**
 * Factory + Strategy:
 * - Factory creates books.
 * - Strategy removes if/else by registering creators per BookType.
 */
public class BookFactory {
    private final Map<BookType, BookCreator> creators = new EnumMap<>(BookType.class);

    public BookFactory() {
        register(BookType.EBOOK, new EBookCreator());
        register(BookType.PHYSICAL, new PhysicalBookCreator());
    }

    public void register(BookType type, BookCreator creator) {
        creators.put(type, creator);
    }

    public Book create(BookCreateRequest request) {
        BookCreator creator = creators.get(request.type());
        if (creator == null) {
            throw new IllegalArgumentException("No creator registered for: " + request.type());
        }
        return creator.create(request);
    }
}

