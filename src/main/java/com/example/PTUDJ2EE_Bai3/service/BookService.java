package com.example.PTUDJ2EE_Bai3.service;

import com.example.PTUDJ2EE_Bai3.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void updateBook(Book book) {
        for (Book b : books) {
            if (b.getId().equals(book.getId())) {
                b.setTitle(book.getTitle());
                b.setAuthor(book.getAuthor());
                break;
            }
        }
    }

    public void deleteBook(Long id) {
        books.removeIf(b -> b.getId().equals(id));
    }
}

