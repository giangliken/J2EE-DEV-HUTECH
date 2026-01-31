package com.towkteam.book_demo_api.services;

import com.towkteam.book_demo_api.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service // Đánh dấu đây là Bean Service [cite: 371]
public class BookService {
    private List<Book> books = new ArrayList<>(); // Lưu dữ liệu tạm trong List

    // 1. Lấy danh sách tất cả sách [cite: 355]
    public List<Book> getAllBooks() {
        return books;
    }

    // 2. Lấy sách theo ID [cite: 358]
    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // 3. Thêm sách mới [cite: 362]
    public void addBook(Book book) {
        books.add(book);
    }

    // 4. Cập nhật sách [cite: 373]
    public void updateBook(int id, Book updatedBook) {
        books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    // 5. Xóa sách [cite: 384]
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}