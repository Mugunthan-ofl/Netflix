package com.netflix.watchlist.repository;

import com.netflix.watchlist.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByGenreIgnoreCase(String genre);

    List<Movie> findByUserUserId(Long userId);

    Optional<Movie> findTopByUserUserIdOrderByRatingDesc(Long userId);
}
