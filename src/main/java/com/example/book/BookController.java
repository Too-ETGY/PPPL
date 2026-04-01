package com.example.book;

public class BookController {
    private BookService bookService;
    private NotificationService notificationService;

    public BookController(BookService bookService, NotificationService notificationService) {
        this.bookService = bookService;
        this.notificationService = notificationService;
    }

    public boolean checkAvailability(int bookId) {
        return bookService.isBookAvailable(bookId);
    }

    public void borrowBook(int bookId) {
        if (bookService.isBookAvailable(bookId)) {
            bookService.borrowBook(bookId);
        }
    }

    public void borrowBook(int bookId, String username, String title) {

        bookService.getAllBooks();

        if (bookService.isBookAvailable(bookId)) {
            bookService.borrowBook(bookId);
            notificationService.sendNotification(username, title);
        }
    }
}
