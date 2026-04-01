package com.example.book;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

// import com.example.book.BookController;
// import com.example.book.BookService;

@ExtendWith(MockitoExtension.class)
public class BookControllerTest {
    @Mock
    BookService bookService;
    @Mock
    NotificationService notificationService;

    @InjectMocks
    BookController controller;

    @Test
    void testCheckAvailability() {

        when(bookService.isBookAvailable(1)).thenReturn(true);

        boolean result = controller.checkAvailability(1);

        assertTrue(result);
        verify(bookService).isBookAvailable(1);
    }


    // Test 1 - Buku Tersedia
    @Test
    void testBorrowBookAvailable() {

        when(bookService.isBookAvailable(1)).thenReturn(true);

        controller.borrowBook(1);

        verify(bookService).borrowBook(1);
    }

    // Test 2 - Buku Tidak Tersedia
    @Test
    void testBorrowBookNotAvailable() {

        when(bookService.isBookAvailable(1)).thenReturn(false);

        controller.borrowBook(1);

        verify(bookService, never()).borrowBook(1);
    }

    @Test
    void testBorrowBookWithNotificationOrder() {

        when(bookService.isBookAvailable(1)).thenReturn(true);

        controller.borrowBook(1, "Budi", "Java coffeshop");

        InOrder inOrder = inOrder(bookService, notificationService);

        inOrder.verify(bookService).getAllBooks();
        inOrder.verify(bookService).borrowBook(1);
        inOrder.verify(notificationService)
            .sendNotification("Budi", "Java coffeshop");
    }
}
