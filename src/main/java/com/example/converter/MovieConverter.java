package com.example.converter;

import com.example.entities.Movie;
import com.example.movie.request.MovieRequest;

public class MovieConverter {
     
	   public static Movie movieDtoToMovie(MovieRequest movieRequest) {
		   Movie movie = Movie.builder()
				   .movieName(movieRequest.getMovieName())
				   .duration(movieRequest.getDuration())
				   .genre(movieRequest.getGenre())
				   .language(movieRequest.getLanguage())
				   .releaseDate(movieRequest.getReleaseDate())
				   .rating(movieRequest.getRating())
				   .build();
		   return movie;
	   }
}
