package com.inspirecamp7.myspringboot4labproject;

import com.inspirecamp7.myspringboot4labproject.entity.Book;
import com.inspirecamp7.myspringboot4labproject.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional // 각 테스트 후 자동 롤백 -> 테스트끼리 데이터 간섭 없음
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        book1 = new Book("스프링 부트 입문", "홍길동", "9788956746425",
                LocalDate.of(2025, 5, 7), 30000);
        book2 = new Book("JPA 프로그래밍", "박둘리", "9788956746432",
                LocalDate.of(2025, 4, 30), 35000);
    }

    @Test
    @DisplayName("도서 등록 테스트")
    void testCreateBook() {
        Book saved = bookRepository.save(book1);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(saved.getAuthor()).isEqualTo("홍길동");
        assertThat(saved.getIsbn()).isEqualTo("9788956746425");
        assertThat(saved.getPrice()).isEqualTo(30000);
        assertThat(saved.getPublishDate()).isEqualTo(LocalDate.of(2025, 5, 7));
    }

    @Test
    @DisplayName("ISBN으로 도서 조회 테스트")
    void testFindByIsbn() {
        bookRepository.save(book1);
        bookRepository.save(book2);

        Optional<Book> found = bookRepository.findByIsbn("9788956746432");

        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(found.get().getAuthor()).isEqualTo("박둘리");
    }

    @Test
    @DisplayName("저자명으로 도서 목록 조회 테스트")
    void testFindByAuthor() {
        bookRepository.save(book1);
        bookRepository.save(book2);

        List<Book> books = bookRepository.findByAuthor("홍길동");

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("스프링 부트 입문");
    }

    @Test
    @DisplayName("도서 정보 수정 테스트")
    void testUpdateBook() {
        Book saved = bookRepository.save(book1);

        saved.setTitle("스프링 부트 실전");
        saved.setPrice(32000);
        bookRepository.flush(); // 변경 감지(Dirty Checking) 결과를 DB에 반영

        Book updated = bookRepository.findById(saved.getId()).orElseThrow();

        assertThat(updated.getTitle()).isEqualTo("스프링 부트 실전");
        assertThat(updated.getPrice()).isEqualTo(32000);
    }

    @Test
    @DisplayName("도서 삭제 테스트")
    void testDeleteBook() {
        Book saved = bookRepository.save(book1);
        Long id = saved.getId();

        bookRepository.deleteById(id);

        assertThat(bookRepository.findById(id)).isEmpty();
        assertThat(bookRepository.findByIsbn("9788956746425")).isEmpty();
    }
}