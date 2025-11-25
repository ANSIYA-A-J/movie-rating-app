package org.example.movie.repository;


import org.example.movie.dto.GetMovieRequest;
import org.example.movie.dto.MovieDTO;
import org.example.movie.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepo extends JpaRepository<Movie, Long> {
    MovieDTO findByMovieCode(GetMovieRequest movieCode);
}
