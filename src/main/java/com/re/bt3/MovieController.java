package com.re.bt3;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private final List<Movie> movies = List.of(
            new Movie("M001", "Inception", "Sci-Fi", 8.8),
            new Movie("M002", "Parasite", "Drama", 8.6),
            new Movie("M003", "Interstellar", "Sci-Fi", 8.7)
    );

    @GetMapping
    public List<Movie> getMovies(@RequestParam(required = false) String genre) {
        if (genre == null || genre.isBlank()) {
            return movies;
        }

        return movies.stream()
                .filter(movie -> movie.genre().equalsIgnoreCase(genre))
                .toList();
    }

    @GetMapping("/{movieId}")
    public ResponseEntity<Movie> getMovieById(@PathVariable String movieId) {
        return movies.stream()
                .filter(movie -> movie.movieId().equalsIgnoreCase(movieId))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public record Movie(String movieId, String title, String genre, double rating) {
    }
}
