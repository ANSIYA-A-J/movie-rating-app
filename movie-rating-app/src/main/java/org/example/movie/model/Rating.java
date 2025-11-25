package org.example.movie.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "rating")
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "movie_id")
    private int movieId;
    @Column(name = "reviewer_name")
    private String reviewerName;
    @Column(name = "score")
    private int score;
    @Column(name = "review_text")
    private String reviewText;
    @Column(name = "rated_on")
    private Date ratedOn;
}
