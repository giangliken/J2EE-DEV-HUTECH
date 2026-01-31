package com.towkteam.book_demo_api.controller;
import com.towkteam.book_demo_api.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.towkteam.book_demo_api.services.BookService;

import java.util.List;

@RestController
@RequestMapping("/api/books") // Đường dẫn gốc cho tất cả API [cite: 406]
public class BookController {

    @Autowired
    private BookService bookService; // Inject Service vào Controller [cite: 409]

    // 1. Xem danh sách sách (GET) [cite: 411]
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // 2. Xem chi tiết sách theo ID (GET) [cite: 416]
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    // 3. Thêm sách (POST) [cite: 420]
    @PostMapping
    public String addBook(@RequestBody Book book) {
        bookService.addBook(book);
        return "Book added successfully!";
    }

    // 4. Sửa sách (PUT) [cite: 428]
    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book updatedBook) {
        bookService.updateBook(id, updatedBook);
        return "Book updated successfully!";
    }

    // 5. Xóa sách (DELETE) [cite: 433]
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "Book deleted successfully!";
    }
}