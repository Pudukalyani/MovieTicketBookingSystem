package com.example.converter;

import com.example.entities.Show;

public class ShowConvertor {
          public static Show showDtoToShow(ShowRequest showRequest) {
        	       Show show = Show.builder()
        	    		        .time(showRequest.getShowStarTime())
        	    		        .date(showRequest.getShowDate())
        	    		        .build();
        	       return show;
          }
}
