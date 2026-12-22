package com.example.library.controller;

import com.example.library.MovieDto;
import io.micronaut.context.annotation.Value;
import io.micronaut.core.type.Argument;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.scheduling.TaskExecutors;
import io.micronaut.scheduling.annotation.ExecuteOn;
import io.micronaut.serde.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.time.Duration;
import java.util.List;

@Controller("/partner/movies")
public class PartnerMovieController {

    private final ObjectMapper mapper;
    private final String url;
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    public PartnerMovieController(ObjectMapper mapper,
                                  @Value("${partner.movies.url}") String url) {
        this.mapper = mapper;
        this.url = url;
    }

    @Get
    @ExecuteOn(TaskExecutors.BLOCKING)
    public HttpResponse<List<MovieDto>> getMovies() {
        try {
            var request = HttpRequest.newBuilder(URI.create(url))
                    .timeout(Duration.ofSeconds(10))
                    .build();
            var response = client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                return HttpResponse.status(HttpStatus.SERVICE_UNAVAILABLE);
            }
            return HttpResponse.ok(mapper.readValue(response.body(),
                    Argument.listOf(MovieDto.class)));
        } catch (Exception e) {
            return HttpResponse.status(HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}