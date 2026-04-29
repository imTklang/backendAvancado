package com.example.frankenstein.adapter.in.web;

import com.example.frankenstein.adapter.in.web.dto.AuthorRequest;
import com.example.frankenstein.adapter.in.web.dto.AuthorResponse;
import com.example.frankenstein.domain.port.in.AuthorUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorUseCase authorUseCase;

    public AuthorController(AuthorUseCase authorUseCase) {
        this.authorUseCase = authorUseCase;
    }

    @GetMapping
    public List<AuthorResponse> listAll() {
        return authorUseCase.listAll();
    }

    @PostMapping
    public AuthorResponse save(@RequestBody AuthorRequest request) {
        return authorUseCase.save(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        authorUseCase.delete(id);
    }
}
