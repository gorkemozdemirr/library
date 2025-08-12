package com.example.library.dto;

import com.example.library.entity.Book;

public class BookDTO {
        private Long id;
        private String title;
        private String author;
        private String genre;
        private int publishYear;
        private boolean available;

        public BookDTO(Book book) {
            this.id = book.getId();
            this.title = book.getTitle();
            this.author = book.getAuthor();
            this.genre = book.getGenre();
            this.publishYear = book.getPublishYear();
            this.available = book.isAvailable();
        }

}


