package com.example.book;

public class BookService {

    public void getAllBooks() {
        // logic ambil semua buku
    }

    public boolean isBookAvailable(int bookId) {
        // logic cek ketersediaan
        return bookId == 1 ? true : false;
    }

    public void borrowBook(int bookId) {
        // logic peminjaman
    }
    
}
