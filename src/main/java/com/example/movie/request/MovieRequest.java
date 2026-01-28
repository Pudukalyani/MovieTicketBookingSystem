package com.example.movie.request;

import java.util.Date;

import com.example.movie.enums.Genre;
import com.example.movie.enums.Language;

public class MovieRequest {
       
	private String movieName;
	private Integer duration;
	private Double  rating;
	private Date releaseDate;
	private Genre genre;
	private Language language;
}
