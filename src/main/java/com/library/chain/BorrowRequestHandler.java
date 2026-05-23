package com.library.chain;

import com.library.models.Book;
import com.library.models.BorrowDecision;
import com.library.models.BorrowRequest;
import com.library.models.User;

public abstract class BorrowRequestHandler {
    private BorrowRequestHandler next;

    public void setNext(BorrowRequestHandler next) {
        this.next = next;
    }

    protected BorrowDecision next(BorrowRequest request, User user, Book book) {
        if (next == null) {
            return BorrowDecision.REJECTED;
        }
        return next.handle(request, user, book);
    }

    public abstract BorrowDecision handle(BorrowRequest request, User user, Book book);
}

