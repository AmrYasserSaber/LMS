# Library Management System

Desktop **JavaFX** application for managing a small library (in-memory) while demonstrating **clean architecture**, **SOLID**, and common **design patterns**.

The app lets you:
- Add books (Physical / EBook)
- View all books
- Add users (Normal / Premium)
- Borrow and return books
- Demo premium-only EBook access (Proxy)
- Process borrow requests through an approval chain (Chain of Responsibility)

No database is used (repositories are in-memory collections).

## Quick start

- Run the app (JavaFX): `mvn javafx:run`
- Build (skip tests): `mvn -DskipTests package`

## Requirements

- Java **17+** (project currently compiles with `maven.compiler.release` in `pom.xml`)
- Maven 3.8+

## How to run

From the project root:

1) Download dependencies + start the JavaFX app

`mvn javafx:run`

2) Build the jar (without running the UI)

`mvn -DskipTests package`

If you see: “JavaFX runtime components are missing”
- Make sure you are running via `mvn javafx:run` (not `java -jar ...`)
- If using an IDE, import as a Maven project and run the Maven goal `javafx:run`

## UI screens

The UI uses FXML and a simple router with a persistent app shell:
- Dashboard
- Books (list + search)
- Add Book (separate page)
- Borrow / Return
- Users

FXML views are under:
- `src/main/resources/com/library/ui/views/`

Controllers are under:
- `src/main/java/com/library/ui/controllers/`

## Project structure

Main packages (all under `src/main/java/com/library/`):
- `models/` domain objects (Book/User/BorrowRecord/etc.)
- `singleton/` main application service entrypoint
- `factory/` book creation (Factory + Strategy registration)
- `decorator/` borrowing-duration extension for premium users
- `proxy/` premium-only EBook access
- `chain/` borrow request approval chain
- `facade/` borrow/return workflow orchestration
- `services/` business services (books/users/borrow/inventory/notifications)
- `services/inventory/` inventory strategy policies per book type
- `repositories/` in-memory repositories
- `ui/` routing helpers
- `utils/` small shared helpers
- `exceptions/` domain exceptions

## Architecture flow

JavaFX UI (FXML)
  -> Controllers (thin)
  -> `LibraryService` (Singleton entrypoint)
  -> Facade / Factory / Proxy / Decorator / Chain / Strategies
  -> Repositories (in-memory)

## Design patterns implemented

1) Singleton
- **What:** One shared instance that owns and wires the app use-cases.
- **Where:** `com.library.singleton.LibraryService`
- **Why:** Centralizes wiring (repositories/services/facade) and provides a single entrypoint for controllers.

2) Factory (Books)
- **What:** Central factory for creating `Book` objects without the UI knowing constructors.
- **Where:** `com.library.factory.BookFactory`, `com.library.factory.BookCreateRequest`
- **Why:** Encapsulates creation rules and makes it easy to add new book types.

3) Strategy (Factory registration)
- **What:** `BookFactory` registers a creator per `BookType` instead of `if/else`.
- **Where:** `com.library.factory.creators.*` (`BookCreator`, `EBookCreator`, `PhysicalBookCreator`)
- **Why:** Extensible creation logic; adding a type is adding a new creator + registration.

4) Decorator (Premium borrowing duration)
- **What:** Wraps a `Book` to extend behavior without modifying the original class.
- **Where:** `com.library.decorator.PremiumBookDecorator`
- **Why:** Premium users borrow for +10 days while keeping the base model unchanged.

5) Proxy (EBook premium access)
- **What:** Controls access to EBook content.
- **Where:** `com.library.proxy.EBookProxy`
- **Why:** Only premium users can read EBook content (throws `UnauthorizedAccessException` otherwise).

6) Chain of Responsibility (Borrow approval)
- **What:** Borrow requests are processed through a chain:
  `LibrarianHandler -> ManagerHandler`.
- **Where:** `com.library.chain.*` (`RequestHandler`, `LibrarianHandler`, `ManagerHandler`)
- **Why:** Separates approval rules into independent handlers.

7) Facade (Borrow workflow)
- **What:** One API that coordinates validation, inventory, approvals, and notifications.
- **Where:** `com.library.facade.BorrowFacade`
- **Why:** Keeps controllers thin and hides multi-step workflow complexity.

8) Observer (Notifications)
- **What:** Notification publisher + subscribers.
- **Where:** `com.library.services.NotificationService` + observers (`ConsoleNotificationObserver`, `NotificationObserver`)
- **Why:** Allows adding new notification targets (UI toast/log/email later) without changing borrow logic.

9) Strategy (Inventory policies, no if/else)
- **What:** Inventory behavior is selected by `BookType` using a policy map.
- **Where:** `com.library.services.InventoryService`, `com.library.services.inventory.*`
- **Why:** EBooks can be borrowed without copy checks; physical books enforce availability.

## Notes

- All data is in-memory and seeded on startup in `LibraryService` (you can change the seed data there).
- JavaFX warnings about native access on macOS are expected with OpenJFX and can be ignored for this project.
