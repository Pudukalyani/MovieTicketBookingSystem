package com.example.movie.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entities.Theater;

public interface TheaterRepository extends JpaRepository<Theater, Integer> {
               Theater findByAddress(String address);
}  
