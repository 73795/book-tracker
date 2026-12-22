package com.example.library;

import io.micronaut.core.annotation.Nullable;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record BookApiResponse(
        Long id,
        String title,
        @Nullable String author,
        @Nullable Integer year,
        @Nullable String genre,
        BookStatus status,
        @Nullable Integer rating
) {
}