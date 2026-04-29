package com.example.frankenstein.service;

import com.example.frankenstein.adapter.in.web.dto.AuthorRequest;
import com.example.frankenstein.adapter.in.web.dto.AuthorResponse;
import com.example.frankenstein.domain.model.Author;
import com.example.frankenstein.domain.port.out.AuthorRepositoryPort;
import com.example.frankenstein.domain.service.AuthorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthorServiceTest {

    @Mock
    private AuthorRepositoryPort repository;

    private AuthorService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new AuthorService(repository);
    }

    @Test
    void cpfNulo_deveThrow() {
        AuthorRequest request = new AuthorRequest("João", null, 30000.0);
        assertThatThrownBy(() -> service.save(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("CPF Inválido!");
    }

    @Test
    void cpfComTamanhoErrado_deveThrow() {
        AuthorRequest request = new AuthorRequest("João", "123", 30000.0);
        assertThatThrownBy(() -> service.save(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("CPF Inválido!");
    }

    @Test
    void rendaAlta_aplicaDesconto15porcento() {
        double income = 60000.0;
        double result = service.applyTax(income);
        assertThat(result).isEqualTo(income * 0.85);
    }

    @Test
    void rendaBaixa_aplicaDesconto7porcento() {
        double income = 30000.0;
        double result = service.applyTax(income);
        assertThat(result).isEqualTo(income * 0.93);
    }

    @Test
    void rendaExatamenteNoLimite_aplicaDesconto7porcento() {
        double income = 50000.0;
        double result = service.applyTax(income);
        assertThat(result).isEqualTo(income * 0.93);
    }

    @Test
    void save_comDadosValidos_retornaAuthorResponse() {
        AuthorRequest request = new AuthorRequest("João", "12345678901", 30000.0);

        Author saved = new Author();
        saved.setId(1L);
        saved.setName("João");
        saved.setCpf("12345678901");
        saved.setAnnualIncome(30000.0 * 0.93);
        saved.setBooks(List.of());

        when(repository.save(any())).thenReturn(saved);

        AuthorResponse response = service.save(request);

        assertThat(response.name()).isEqualTo("João");
        assertThat(response.annualIncome()).isEqualTo(30000.0 * 0.93);
        assertThat(response.bookTitles()).isEmpty();
    }
}
