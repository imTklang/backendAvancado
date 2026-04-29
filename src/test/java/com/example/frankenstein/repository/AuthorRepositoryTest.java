package com.example.frankenstein.repository;

import com.example.frankenstein.adapter.out.persistence.AuthorJpaRepository;
import com.example.frankenstein.domain.model.Author;
import com.example.frankenstein.domain.model.Book;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@TestPropertySource(properties = "spring.jpa.properties.hibernate.generate_statistics=true")
class AuthorRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AuthorJpaRepository repository;

    @BeforeEach
    void setUp() {
        for (int i = 1; i <= 5; i++) {
            Author author = new Author();
            author.setName("Autor " + i);
            author.setCpf("1234567890" + i);
            author.setAnnualIncome(30000.0);
            author = entityManager.persist(author);

            for (int j = 1; j <= 3; j++) {
                Book book = new Book();
                book.setTitle("Livro " + j + " do Autor " + i);
                book.setAuthor(author);
                entityManager.persist(book);
            }
        }
        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void findAllWithBooks_deveUsarUmaSoQuerySemN1() {
        Statistics stats = entityManager.getEntityManager()
                .getEntityManagerFactory()
                .unwrap(org.hibernate.SessionFactory.class)
                .getStatistics();
        stats.clear();

        List<Author> authors = repository.findAllWithBooks();

        long queryCount = stats.getQueryExecutionCount();
        assertThat(queryCount).as("Deve executar apenas 1 query (JOIN FETCH), sem N+1").isEqualTo(1);
        assertThat(authors).hasSize(5);
        assertThat(authors.get(0).getBooks()).hasSize(3);
    }
}
