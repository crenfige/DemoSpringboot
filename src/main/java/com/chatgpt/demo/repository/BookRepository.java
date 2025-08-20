package com.chatgpt.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chatgpt.demo.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthor(String author);
}