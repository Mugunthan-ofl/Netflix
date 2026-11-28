package com.netflix.watchlist.controller;

import com.netflix.watchlist.entity.Movie;
import com.netflix.watchlist.repository.MovieRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // 5. Update Movie Rating  (body example: {"rating": 3})
    @PutMapping("/movie/{movieId}")
    public Movie updateRating(@PathVariable Long movieId, @RequestBody Movie updated) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found"));
        movie.setRating(updated.getRating());
        return movieRepository.save(movie);
    }

    // 6. Delete Movie from Watchlist
    @DeleteMapping("/movie/{movieId}")
    public String deleteMovie(@PathVariable Long movieId) {
        if (!movieRepository.existsById(movieId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found");
        }
        movieRepository.deleteById(movieId);
        return "Movie deleted";
    }

    // 7. Get Movies By Genre
    @GetMapping("/movies/genre/{genre}")
    public List<Movie> getByGenre(@PathVariable String genre) {
        return movieRepository.findByGenreIgnoreCase(genre);
    }
}
