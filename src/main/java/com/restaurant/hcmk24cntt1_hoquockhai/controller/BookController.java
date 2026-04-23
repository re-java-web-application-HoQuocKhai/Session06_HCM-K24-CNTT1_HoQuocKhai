package com.restaurant.hcmk24cntt1_hoquockhai.controller;


import com.restaurant.hcmk24cntt1_hoquockhai.model.Book;
import com.restaurant.hcmk24cntt1_hoquockhai.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public String getBookList(ModelMap model) {
        List<Book> books = bookService.getAll();
        long premiumCount = books.stream().filter(b -> b.getPrice() >= 300000).count();
        model.put("books", books);
        model.put("premiumCount", premiumCount);
        model.put("pageTitle", "Danh Sách Sách");
        return "book/list";
    }

    @GetMapping("/{id}")
    public String getBookDetail(@PathVariable("id") int id, ModelMap model) {
        Optional<Book> bookOpt = bookService.findById(id);
        if (bookOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy sách với ID: " + id);
        }
        model.put("book", bookOpt.get());
        model.put("pageTitle", "Chi Tiết Sách: " + bookOpt.get().getName());
        return "book/detail";
    }
}
