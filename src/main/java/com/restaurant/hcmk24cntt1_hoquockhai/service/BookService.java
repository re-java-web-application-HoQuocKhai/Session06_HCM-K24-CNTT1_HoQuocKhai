package com.restaurant.hcmk24cntt1_hoquockhai.service;

import com.restaurant.hcmk24cntt1_hoquockhai.model.Book;
import com.restaurant.hcmk24cntt1_hoquockhai.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public Optional<Book> findById(int id) {
        return bookRepository.findById(id);
    }
}
