package com.restaurant.hcmk24cntt1_hoquockhai.repository;

import com.restaurant.hcmk24cntt1_hoquockhai.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
    private final List<Book> books;

    public BookRepository() {
        books = new ArrayList<>();
        books.add(new Book(1, "Lập Trình Java Căn Bản", "Nguyễn Văn An", 350000));
        books.add(new Book(2, "HTML & CSS Cho Người Mới", "Trần Thị Bình", 180000));
        books.add(new Book(3, "Spring Framework Thực Chiến", "Lê Văn Cường", 420000));
        books.add(new Book(4, "Thiết Kế Cơ Sở Dữ Liệu", "Phạm Thị Dung", 280000));
    }

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst();
    }
}
