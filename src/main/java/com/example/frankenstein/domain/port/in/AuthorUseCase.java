package com.example.frankenstein.domain.port.in;

import com.example.frankenstein.adapter.in.web.dto.AuthorRequest;
import com.example.frankenstein.adapter.in.web.dto.AuthorResponse;

import java.util.List;

public interface AuthorUseCase {
    List<AuthorResponse> listAll();
    AuthorResponse save(AuthorRequest request);
    void delete(Long id);
}
