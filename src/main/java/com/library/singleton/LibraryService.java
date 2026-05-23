package com.library.singleton;

import com.library.chain.RequestHandler;
import com.library.facade.BorrowFacade;
import com.library.factory.BookCreateRequest;
import com.library.factory.BookFactory;
import com.library.models.Book;
import com.library.models.BookType;
import com.library.models.BorrowRecord;
import com.library.models.EBook;
import com.library.models.PremiumUser;
import com.library.models.User;
import com.library.proxy.EBookProxy;
import com.library.repositories.BookRepository;
import com.library.repositories.BorrowRepository;
import com.library.repositories.UserRepository;
import com.library.services.BookService;
import com.library.services.BorrowService;
import com.library.services.ConsoleNotificationObserver;
import com.library.services.InventoryService;
import com.library.services.NotificationService;
import com.library.services.UserService;

import java.util.List;

/**
 * Singleton owner of the application "use-cases".
 * Controllers call into this service; domain logic stays in facade/factory/proxy/chain/services.
 */
public final class LibraryService {
    private static volatile LibraryService instance;

    private final BookRepository bookRepository = new BookRepository();
    private final UserRepository userRepository = new UserRepository();
    private final BorrowRepository borrowRepository = new BorrowRepository();

    private final BookService bookService = new BookService(bookRepository);
    private final UserService userService = new UserService(userRepository);
    private final InventoryService inventoryService = new InventoryService(bookRepository);
    private final BorrowService borrowService = new BorrowService(borrowRepository);
    private final NotificationService notificationService = new NotificationService();

    private final BookFactory bookFactory = new BookFactory();
    private final EBookProxy eBookProxy = new EBookProxy();
    private final RequestHandler requestHandler = new RequestHandler();
    private final BorrowFacade borrowFacade = new BorrowFacade(
            bookService,
            userService,
            inventoryService,
            borrowService,
            notificationService,
            requestHandler
    );

    private LibraryService() {
        notificationService.subscribe(new ConsoleNotificationObserver());
        seedExampleData();
    }

    public static LibraryService getInstance() {
        LibraryService result = instance;
        if (result == null) {
            synchronized (LibraryService.class) {
                result = instance;
                if (result == null) {
                    instance = result = new LibraryService();
                }
            }
        }
        return result;
    }

    public List<Book> listBooks() {
        return bookService.list();
    }

    public void addBook(BookCreateRequest request) {
        Book book = bookFactory.create(request);
        bookService.add(book);
    }

    public List<User> listUsers() {
        return userService.list();
    }

    public void addUser(String name, boolean premium) {
        User user = premium ? new PremiumUser(name) : new User(name);
        userService.add(user);
    }

    public List<BorrowRecord> listBorrowRecords() {
        return borrowService.list();
    }

    public void borrow(String userId, String bookId) {
        borrowFacade.borrow(userId, bookId);
    }

    public void returnBook(String recordId) {
        borrowFacade.returnBook(recordId);
    }

    public String accessEBookContent(String userId, String bookId) {
        User user = userService.get(userId);
        Book book = bookService.get(bookId);
        if (book.getType() != BookType.EBOOK) {
            throw new IllegalArgumentException("Not an ebook");
        }
        return eBookProxy.access((EBook) book, user);
    }

    private void seedExampleData() {
        User alice = userService.add(new User("Alice"));
        User bob = userService.add(new PremiumUser("Bob"));

        Book physical = bookService.add(bookFactory.create(new BookCreateRequest(
                BookType.PHYSICAL,
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                3,
                null
        )));

        Book ebook = bookService.add(bookFactory.create(new BookCreateRequest(
                BookType.EBOOK,
                "Design Patterns",
                "GoF",
                "9780201633610",
                1,
                "This is a placeholder ebook content."
        )));

        // Optional: keep app interesting on first run
        borrowFacade.borrow(alice.getId(), physical.getId());
        borrowFacade.borrow(bob.getId(), ebook.getId());
    }
}
