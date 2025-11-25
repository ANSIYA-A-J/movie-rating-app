package org.example.movie.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddMovieRequest {
    @NonNull
    private int movieCode;
    @NonNull
    private String title;
    @NonNull
    private String director;
    @NonNull
    private int releaseYear;
}
