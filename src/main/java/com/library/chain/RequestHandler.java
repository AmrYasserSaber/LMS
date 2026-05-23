package com.library.chain;

import com.library.models.Book;
import com.library.models.BorrowDecision;
import com.library.models.BorrowRequest;
import com.library.models.User;

/**
 * Chain of Responsibility entrypoint.
 */
public class RequestHandler {
    private final BorrowRequestHandler first;

    public RequestHandler() {
        BorrowRequestHandler librarian = new LibrarianHandler();
        BorrowRequestHandler manager = new ManagerHandler();
        librarian.setNext(manager);
        this.first = librarian;
    }

    public BorrowDecision handle(BorrowRequest request, User user, Book book) {
        return first.handle(request, user, book);
    }
}

