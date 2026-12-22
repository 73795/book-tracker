package com.example.library.controller;

import com.example.library.Author;
import com.example.library.repository.AuthorRepository;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;

@Controller("/authors")
public class AuthorController {

    private final AuthorRepository authorRepository;

    public AuthorController(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Get
    public Iterable<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Post
    public HttpResponse<Author> createAuthor(@Body Author author) {
        System.out.println("FIRST NAME: " + author.getFirstName());
        System.out.println("LAST NAME: " + author.getLastName());

        Author savedAuthor = authorRepository.save(author);
        return HttpResponse.created(savedAuthor);
    }
}