package com.example.converter;

import com.example.entities.Theater;

public class TheaterConverter {
                public static Theater theaterDtoTheater(TheaterRequest theaterRequest) {
                	    Theater theater = Theater.builder()
                	    		.name(theaterRequest.getName())
                	    .address(theaterRequest.getAddress())
                	    .build();
                	    return theater;
                }
}
