package com.example.movie.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.converter.MovieConverter;
import com.example.entities.Movie;
import com.example.exceptions.MovieAlreadyExist;
import com.example.movie.Repository.MovieRepository;
import com.example.movie.request.MovieRequest;

@Service
public class MovieService {
	          @Autowired
	          private MovieRepository movieRepository;
             
	          public String addMovie(MovieRequest movieRequest) {
            	            Movie movieByName = movieRepository.findByMovieName(movieRequest.getMovieName());
             
             
             if(movieByName  != null && movieByName.getLanguage().equals(movieRequest.getLanguage())) {
            	            throw new MovieAlreadyExist();
            	                }
             
                Movie movie = MovieConverter.movieDtoToMovie(movieRequest);
                
                movieRepository.save(movie);
                return "The movie has been added sucessfully";
	          }
}
