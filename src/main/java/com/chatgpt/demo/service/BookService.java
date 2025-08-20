package com.chatgpt.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.chatgpt.demo.entity.Book;
import com.chatgpt.demo.repository.BookRepository;

@Service
public class BookService {
    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAll() {
        return repo.findAll();
    }

    public Book save(Book b) {
        return repo.save(b);
    }
}