package com.example.library;

import io.micronaut.core.annotation.Nullable;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record MovieDto(Long id, String title, @Nullable String director,
                       @Nullable Integer year, @Nullable String genre,
                       @Nullable Boolean watched) {
}