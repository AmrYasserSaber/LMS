package com.library.chain;

import com.library.models.Book;
import com.library.models.BorrowDecision;
import com.library.models.BorrowRequest;
import com.library.models.User;

public class ManagerHandler extends BorrowRequestHandler {
    @Override
    public BorrowDecision handle(BorrowRequest request, User user, Book book) {
        if (book.getBorrowDurationDays() <= 30) {
            return BorrowDecision.APPROVED;
        }
        return BorrowDecision.REJECTED;
    }
}

