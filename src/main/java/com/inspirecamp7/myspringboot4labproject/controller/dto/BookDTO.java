package com.inspirecamp7.myspringboot4labproject.controller.dto;

import com.inspirecamp7.myspringboot4labproject.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public class BookDTO {

    // 도서 생성 요청
    public static class BookCreateRequest {

        @NotBlank(message = "제목은 필수 입력 항목입니다.")
        private String title;

        @NotBlank(message = "저자는 필수 입력 항목입니다.")
        private String author;

        @NotBlank(message = "ISBN은 필수 입력 항목입니다.")
        private String isbn;

        @NotNull(message = "가격은 필수 입력 항목입니다.")
        @PositiveOrZero(message = "가격은 0 이상이어야 합니다.")
        private Integer price;

        @NotNull(message = "출판일자는 필수 입력 항목입니다.")
        private LocalDate publishDate;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }

        public String getIsbn() { return isbn; }
        public void setIsbn(String isbn) { this.isbn = isbn; }

        public Integer getPrice() { return price; }
        public void setPrice(Integer price) { this.price = price; }

        public LocalDate getPublishDate() { return publishDate; }
        public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }

        // DTO -> Entity
        public Book toEntity() {
            return new Book(title, author, isbn, publishDate, price);
        }
    }

    // 도서 수정 요청 (값이 들어온 필드만 수정하므로 필수 검증 없음)
    public static class BookUpdateRequest {

        private String title;
        private String author;

        @PositiveOrZero(message = "가격은 0 이상이어야 합니다.")
        private Integer price;

        private LocalDate publishDate;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }

        public Integer getPrice() { return price; }
        public void setPrice(Integer price) { this.price = price; }

        public LocalDate getPublishDate() { return publishDate; }
        public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }
    }

    // 도서 응답
    public static class BookResponse {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        // Entity -> DTO
        public static BookResponse from(Book book) {
            BookResponse response = new BookResponse();
            response.id = book.getId();
            response.title = book.getTitle();
            response.author = book.getAuthor();
            response.isbn = book.getIsbn();
            response.price = book.getPrice();
            response.publishDate = book.getPublishDate();
            return response;
        }

        public Long getId() { return id; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public String getIsbn() { return isbn; }
        public Integer getPrice() { return price; }
        public LocalDate getPublishDate() { return publishDate; }
    }
}