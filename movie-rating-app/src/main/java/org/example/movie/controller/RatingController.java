package org.example.movie.controller;

import org.example.movie.dto.AddMovieRequest;
import org.example.movie.dto.GetMovieRequest;
import org.example.movie.dto.MovieDTO;
import org.example.movie.service.RatingService;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping(value ="/api", produces = "application/json")
public class RatingController {
    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @PostMapping(path="/movies")
    private void addMovies(@Validated @RequestParam AddMovieRequest addMovieRequest){
        ratingService.addMovies(addMovieRequest);
    }
    @GetMapping(path="/movies/{movieCode}")
    private MovieDTO getMovies(@RequestParam GetMovieRequest getMovieRequest){
        return ratingService.getMovies(getMovieRequest);
    }
}
