package com.example.movie.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entities.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
         
	Movie findByMovieName(String name);
}
