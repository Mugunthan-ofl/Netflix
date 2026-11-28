package com.netflix.watchlist.controller;

import com.netflix.watchlist.entity.Movie;
import com.netflix.watchlist.entity.User;
import com.netflix.watchlist.repository.MovieRepository;
import com.netflix.watchlist.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class UserController {

    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public UserController(UserRepository userRepository, MovieRepository movieRepository) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    // 1. Add User
    @PostMapping("/user")
    public User addUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // 2. Add Movie to User Watchlist
    @PostMapping("/user/{userId}/movie")
    public Movie addMovie(@PathVariable Long userId, @RequestBody Movie movie) {
        User user = findUser(userId);
        movie.setUser(user);
        return movieRepository.save(movie);
    }

    // 3. Get All Users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 4. Get All Movies of a User
    @GetMapping("/user/{userId}/movies")
    public List<Movie> getMoviesOfUser(@PathVariable Long userId) {
        findUser(userId);
        return movieRepository.findByUserUserId(userId);
    }

    // 8. Get Highest Rated Movie of a User
    @GetMapping("/user/{userId}/topmovie")
    public Movie getTopMovie(@PathVariable Long userId) {
        findUser(userId);
        return movieRepository.findTopByUserUserIdOrderByRatingDesc(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User has no movies"));
    }

    private User findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }
}
