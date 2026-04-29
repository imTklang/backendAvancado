package com.example.frankenstein.domain.port.out;

import com.example.frankenstein.domain.model.Author;

import java.util.List;

public interface AuthorRepositoryPort {
    List<Author> findAllWithBooks();
    Author save(Author author);
    void deleteById(Long id);
}
