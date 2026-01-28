package com.example.movie.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.converter.ShowConvertor;
import com.example.entities.Movie;
import com.example.entities.Show;
import com.example.entities.Theater;
import com.example.movie.Repository.MovieRepository;

@Service

public class ShowService {
	
	   @Autowired
	   private MovieRepository mvoieRepository;
	   
	   @Autowired
	   private TheaterRepository theaterRepository;
	   
          public String addShow(ShowRequest showRequest) {
        	     Show show = ShowConvertor.showDtoToShow(showRequest);
        	     
        	     Optional<Movie> movieOpt = movieRepository.findById(showRequest.getMovieId());
        	     if(movieOpt.isEmpty()) {
        	    	 throw new MovieDoesNotExists();
        	     }
        	    
        	     Optional<Theater> theater = theaterRepository.findById(showRequest.getTheaterId());
        	     if(theaterOpt.isEmpty()) {
        	    	 throw new TheaterDoesNotExists();
        	     }
        	     
        	     Theater theater = theaterOpt.get();
        	     Movie movie = movieOpt.get();
        	     
        	     show.setMovie(movie);
        	     show.setTheater(theater);
        	     show = showRepository.save(show);
        	     
        	     movie.getShows().add(show);
        	     theater.getShowList().add(show);
        	     
        	     movieRepository.save(movie);
        	     theaterRepository.save(theater);
        	     
        	     return "Show has been added Sucessfully";
          }
          
          public String associateShowSeats(ShowSeatRequest showRequest) throws ShowDoesNotExists {
        	  Optional<Show> showOpt = showRepository.findById(showSeatRequest.getShowId());
        	  if(showOpt.isEmpty()) {
        		  throw new showDoesNotExists();
        	  }
        	  Show show = showOpt.isEmpty();
        	  Theater theater = show.getTheater();
        	  
        	  List<TheaterSeat> theaterSeatList = theater.getTheaterSeatList();
        	  List<ShowSeat> showSeatList = show.getShowSeatList();
        	  
        	  for(TheaterSeat theaterSeat : theaterSeatList) {
        		  ShowSeat showSeat = new ShowSeat();
        		  showSeat.setSeatNo(theaterSeat.getSeatNo());
        		  showSeat.setSeatType(theaterSeat.getSeatType());
        		  if(showSeat.getSeatType().equals(SeatType.CLASSIC)) {
        			  showSeat.setPrice(showSeatRequest.getPriceOfClassicSeat())
        		  } else {
        			  showSeat.setPrice(showSeatRequest.getPriceOfPremimumSeat());
        		  }
        	  }
        	  
        	  
        	            }
}
