package org.example.movie.service;

import org.example.movie.dto.AddMovieRequest;
import org.example.movie.dto.GetMovieRequest;
import org.example.movie.dto.MovieDTO;
import org.example.movie.model.Movie;
import org.example.movie.repository.RatingRepo;
import org.springframework.stereotype.Service;

@Service
public class RatingService {
    private final RatingRepo ratingRepo;

    public RatingService(RatingRepo ratingRepo) {
        this.ratingRepo = ratingRepo;
    }

    public void addMovies(AddMovieRequest addMovieRequest){
        Movie movie = Movie.builder()
                .movieCode(201)
                .title("Orma")
                .director("ABC")
                .releaseYear(2020)
                .build();
        addMovieRequest.setMovieCode(movie.getMovieCode());
        addMovieRequest.setTitle(movie.getTitle());
        addMovieRequest.setDirector(movie.getDirector());
        addMovieRequest.setReleaseYear(movie.getReleaseYear());
        ratingRepo.save(movie);
    }
    public MovieDTO getMovies(GetMovieRequest getMovieRequest){
        return ratingRepo.findByMovieCode(getMovieRequest);
    }
}
