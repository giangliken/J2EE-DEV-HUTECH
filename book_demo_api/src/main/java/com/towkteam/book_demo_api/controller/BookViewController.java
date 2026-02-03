package com.towkteam.book_demo_api.controller;

import com.towkteam.book_demo_api.model.Book;
import com.towkteam.book_demo_api.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books-ui")
public class BookViewController {

    @Autowired
    private BookService bookService;

    // 1. Màn hình danh sách sách
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "book-list"; // Trả về file giao diện book-list.html
    }

    // 2. Màn hình form thêm sách
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book()); // Tạo object rỗng để hứng dữ liệu
        return "add-book"; // Trả về file giao diện add-book.html
    }

    // 3. Xử lý nút LƯU khi thêm sách
    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Book book) {
        bookService.addBook(book); // Gọi service để lưu xuống database/list
        return "redirect:/books-ui"; // Lưu xong thì quay lại trang danh sách
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id);
        if (book != null) {
            model.addAttribute("book", book);
            return "edit-book"; // Trả về file giao diện edit-book.html (cần tạo file này)
        }
        return "redirect:/books-ui"; // Nếu không tìm thấy sách thì quay về danh sách
    }

    // Xử lý cập nhật thông tin sách
    @PostMapping("/update")
    public String updateBook(@ModelAttribute("book") Book book) {
        bookService.updateBook(book.getId(), book);
        return "redirect:/books-ui";
    }

    // 4. Xử lý nút XÓA (để đơn giản mình dùng GET request)
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books-ui";
    }
}