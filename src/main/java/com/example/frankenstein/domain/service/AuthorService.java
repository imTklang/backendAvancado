package com.example.frankenstein.domain.service;

import com.example.frankenstein.adapter.in.web.dto.AuthorRequest;
import com.example.frankenstein.adapter.in.web.dto.AuthorResponse;
import com.example.frankenstein.domain.model.Author;
import com.example.frankenstein.domain.port.in.AuthorUseCase;
import com.example.frankenstein.domain.port.out.AuthorRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService implements AuthorUseCase {

    private final AuthorRepositoryPort repository;

    public AuthorService(AuthorRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public List<AuthorResponse> listAll() {
        return repository.findAllWithBooks().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public AuthorResponse save(AuthorRequest request) {
        validateCpf(request.cpf());

        Author author = new Author();
        author.setName(request.name());
        author.setCpf(request.cpf());
        author.setAnnualIncome(applyTax(request.annualIncome()));

        Author saved = repository.save(author);
        return new AuthorResponse(saved.getId(), saved.getName(), saved.getAnnualIncome(), List.of());
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void validateCpf(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            throw new IllegalArgumentException("CPF Inválido!");
        }
    }

    public double applyTax(double income) {
        return income > 50000 ? income * 0.85 : income * 0.93;
    }

    private AuthorResponse toResponse(Author author) {
        List<String> titles = author.getBooks() != null
                ? author.getBooks().stream().map(b -> b.getTitle()).toList()
                : List.of();
        return new AuthorResponse(author.getId(), author.getName(), author.getAnnualIncome(), titles);
    }
}
