package com.example.movie.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entities.Ticket;
import com.example.movie.Repository.ShowRepository;
import com.example.movie.Repository.UserRepository;

@Service
public class TicketService {
         
	@Autowired
	 private TicketRepository ticketRepository;
	
	@Autowired
	private ShowRepository showReository;
	
	@Autowired
	private UserRepository userRepository;
	
	public TicketResponse ticketBooking(TicketRequest ticketReuqest) throws SeatNotAvailable, UserDoesNotExists, ShowDoesNotExists {
		  Optional<show> showOpt = showRepository.findBy(ticketRequest.getShowId());
		  if(showOpt.isEmpty()) {
			  throw new ShowDoesNotExists();
		  }
		  Optional<User> userOpt = userRepository.findById(ticketRequest.getUserId());
		  if(userOpt.isEmpty()) {
			  throw new UserDoesNotExists();
		  }
		  Use user = userOpt.get();
		  Show show = ShowOpt.get();
		  
		  Boolean isSeatAvailable = isSeatAvailable(show.getShowSeatList(), ticketRequest.getRequestSeats());
		  
		  if(!isSeatAvailable) {
			  throw new SeatNotAvailable();
		  }
		  
		  Integer getPriceAndAssignSeats = getPriceAndAssignSeats(show.getShowSeatList(), ticketRequest.getRequestSeats());
		  String seats = listToString(ticketRequest.getRequestSeats());
		  
		  Ticket ticket = new Ticket();
		  
	}
}
