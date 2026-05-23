package com.library.facade;

import com.library.chain.RequestHandler;
import com.library.exceptions.BorrowLimitExceededException;
import com.library.models.Book;
import com.library.models.BookType;
import com.library.models.BorrowDecision;
import com.library.models.BorrowRecord;
import com.library.models.BorrowRequest;
import com.library.models.User;
import com.library.services.BookService;
import com.library.services.BorrowService;
import com.library.services.InventoryService;
import com.library.services.NotificationService;
import com.library.services.UserService;
import com.library.strategy.BorrowStrategy;
import com.library.strategy.NormalBorrowStrategy;
import com.library.strategy.PremiumBorrowStrategy;
import com.library.utils.DateUtils;

import java.time.LocalDate;

/**
 * Facade that hides multi-step borrowing workflow from UI/controllers.
 */
public class BorrowFacade {
    private final BookService bookService;
    private final UserService userService;
    private final InventoryService inventoryService;
    private final BorrowService borrowService;
    private final NotificationService notificationService;
    private final RequestHandler requestHandler;

    public BorrowFacade(
            BookService bookService,
            UserService userService,
            InventoryService inventoryService,
            BorrowService borrowService,
            NotificationService notificationService,
            RequestHandler requestHandler
    ) {
        this.bookService = bookService;
        this.userService = userService;
        this.inventoryService = inventoryService;
        this.borrowService = borrowService;
        this.notificationService = notificationService;
        this.requestHandler = requestHandler;
    }

    public void borrow(String userId, String bookId) {
        User user = userService.get(userId);
        Book book = bookService.get(bookId);

        if (borrowService.hasActiveBorrowForBook(userId, bookId)) {
            throw new IllegalStateException("User already has an active borrow for this book.");
        }

        if (!inventoryService.isAvailable(bookId)) {
            throw new IllegalStateException("No copies available");
        }

        BorrowStrategy strategy = user.isPremium() ? new PremiumBorrowStrategy() : new NormalBorrowStrategy();
        if (book.getType() != BookType.EBOOK) {
            int maxBorrow = strategy.maxActiveBorrows(user);
            if (borrowService.listActiveByUser(userId).size() >= maxBorrow) {
                throw new BorrowLimitExceededException("Borrow limit exceeded (max " + maxBorrow + ")");
            }
        }

        Book effectiveBook = strategy.decorateBookIfNeeded(user, book);
        BorrowRequest request = new BorrowRequest(userId, bookId, LocalDate.now());
        BorrowDecision decision = requestHandler.handle(request, user, effectiveBook);
        if (decision != BorrowDecision.APPROVED) {
            throw new IllegalStateException("Borrow request rejected");
        }

        inventoryService.decrement(bookId);

        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = DateUtils.addDays(borrowDate, effectiveBook.getBorrowDurationDays());
        BorrowRecord record = new BorrowRecord(userId, bookId, borrowDate, dueDate);
        borrowService.create(record);

        notificationService.notifyBorrowed(user, book, record.getId());
    }

    public void returnBook(String recordId) {
        BorrowRecord record = borrowService.returnBook(recordId);
        inventoryService.increment(record.getBookId());

        User user = userService.get(record.getUserId());
        Book book = bookService.get(record.getBookId());
        notificationService.notifyReturned(user, book, record.getId());
    }
}
