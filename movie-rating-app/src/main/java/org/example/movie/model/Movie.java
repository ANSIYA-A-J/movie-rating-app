package org.example.movie.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "movie")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "movie_code")
    private int movieCode;
    @Column(name = "title")
    private String title;
    @Column(name = "director")
    private String director;
    @Column(name = "release_year")
    private int releaseYear;
}
