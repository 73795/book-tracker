package com.example.library.controller;

import com.example.library.Author;
import com.example.library.Book;
import com.example.library.BookApiResponse;
import com.example.library.Category;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.CategoryRepository;
import com.example.library.service.BookService;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

import java.util.ArrayList;
import java.util.List;

@Controller("/api/books")
public class BookApiController {

    private final BookService bookService;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    public BookApiController(BookService bookService,
                             AuthorRepository authorRepository,
                             CategoryRepository categoryRepository) {
        this.bookService = bookService;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
    }

    @Get
    public List<BookApiResponse> getBooks() {
        List<BookApiResponse> result = new ArrayList<>();

        for (Book book : bookService.getAllBooks()) {
            result.add(toResponse(book));
        }

        return result;
    }

    private BookApiResponse toResponse(Book book) {
        String author = null;
        if (book.getAuthorId() != null) {
            author = authorRepository.findById(book.getAuthorId())
                    .map(a -> a.getFirstName() + " " + a.getLastName())
                    .orElse(null);
        }

        String genre = null;
        if (book.getCategoryId() != null) {
            genre = categoryRepository.findById(book.getCategoryId())
                    .map(Category::getName)
                    .orElse(null);
        }

        return new BookApiResponse(book.getId(), book.getTitle(), author,
                book.getPublicationYear(), genre,
                book.getStatus(), book.getRating());
    }
}