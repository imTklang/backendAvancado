package com.example.frankenstein.adapter.out.persistence;

import com.example.frankenstein.domain.model.Author;
import com.example.frankenstein.domain.port.out.AuthorRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AuthorRepositoryAdapter implements AuthorRepositoryPort {

    private final AuthorJpaRepository jpaRepository;

    public AuthorRepositoryAdapter(AuthorJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Author> findAllWithBooks() {
        return jpaRepository.findAllWithBooks();
    }

    @Override
    public Author save(Author author) {
        return jpaRepository.save(author);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
