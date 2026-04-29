package com.example.frankenstein.config;

import com.example.frankenstein.domain.model.Author;
import com.example.frankenstein.domain.model.Book;
import com.example.frankenstein.adapter.out.persistence.AuthorJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDatabase(AuthorJpaRepository repository) {
        return args -> {
            if (repository.count() > 0) return;

            for (int i = 1; i <= 50; i++) {
                Author author = new Author();
                author.setName("Autor " + i);
                author.setCpf(String.format("%011d", i));
                author.setAnnualIncome(30000.0 + (i * 500));

                List<Book> books = new ArrayList<>();
                for (int j = 1; j <= 3; j++) {
                    Book book = new Book();
                    book.setTitle("Livro " + j + " — " + author.getName());
                    book.setAuthor(author);
                    books.add(book);
                }
                author.setBooks(books);
                repository.save(author);
            }

            System.out.println(">>> Banco populado com 50 autores e 150 livros.");
        };
    }
}
