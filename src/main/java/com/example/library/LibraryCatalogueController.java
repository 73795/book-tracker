package com.example.library;


import io.micronaut.http.annotation.*;

@Controller("/library-catalogue")
public class LibraryCatalogueController {

    @Get(uri="/", produces="text/plain")
    public String index() {
        return "Example Response";
    }
}