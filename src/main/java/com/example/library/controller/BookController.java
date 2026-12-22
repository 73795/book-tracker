package com.example.library.controller;

import com.example.library.Book;
import com.example.library.service.BookService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.validation.Validated;
import jakarta.validation.Valid;

import java.util.Optional;

@Validated
@Controller("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @Get
    public Iterable<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @Get("/{id}")
    public HttpResponse<Book> getBookById(Long id) {
        Optional<Book> book = bookService.getBookById(id);

        return book.map(HttpResponse::ok)
                .orElse(HttpResponse.notFound());
    }

    @Post
    public HttpResponse<Book> createBook(@Body @Valid Book book) {
        Book savedBook = bookService.createBook(book);
        return HttpResponse.created(savedBook);
    }

    @Put("/{id}")
    public HttpResponse<Book> updateBook(Long id, @Body @Valid Book book) {
        Optional<Book> updatedBook = bookService.updateBook(id, book);

        return updatedBook.map(HttpResponse::ok)
                .orElse(HttpResponse.notFound());
    }

    @Delete("/{id}")
    public HttpResponse<?> deleteBook(Long id) {
        boolean deleted = bookService.deleteBook(id);

        if (!deleted) {
            return HttpResponse.notFound();
        }

        return HttpResponse.noContent();
    }

    @Get("/search")
    public Iterable<Book> searchBooks(@QueryValue String title) {
        return bookService.searchBooks(title);
    }
}