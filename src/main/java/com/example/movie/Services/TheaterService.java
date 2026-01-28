package com.example.movie.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entities.Theater;
import com.example.entities.TheaterSeat;
import com.example.exceptions.TheaterDoesNotExists;
import com.example.movie.Repository.TheaterRepository;
import com.example.movie.enums.SeatType;
import com.example.movie.request.TheaterSeatRequest;

@Service
public class TheaterService {
     
	  @Autowired
	  private TheaterRepository theaterRepository;
	  
	  
	  public String addTheater(TheaterRequest theaterRequest) throws TheaterIsExist {
		  if(theaterRepository.findByAddress(TheaterRequest.getAddress()) != null) {
			  throw new TheaterIsExist();
		  }
		  
		  Theater theater = TheaterConvertor.theaterDtoToTheater(theaterRequest);
		  return "Theater has been saved Sucessfully";
	  }
	  
	  public String addTheaterSeat(TheaterSeatRequest entryDto) throws TheaterDoesNotExists {
		  if(theaterRepository.findByAddress(entryDto.getAddress()) == null) {
			  throw new TheaterDoesNotExists();
		  }
		  Integer noOfSeatsInRow = entryDto.getNoOfSeatInRow();
		  Integer noOfPremimumSeats = entryDto.getNoOfPremimumSeat();
		  Integer noOfClassicSeat = entryDto.getNoOfClassicSeat();
		  String address = entryDto.getAddress();
		   
		  Theater theater = theaterRepository.findByAddress(address);
		  
		  List<TheaterSeat> seatList = theater.getTheaterSeatList();
		  int counter = 1;
		  int fill = 0;
		  char ch = 'A';
		  
		  for(int i = 1; i <= noOfClassicSeat; i++) {
			  String seatNo = Integer.toString(counter) + ch;
			  ch++;
			  fill++;
			  if(fill == nofOfSeatsInRow) {
				  fill = 0;
				  counter++;
				  ch = 'A';
			  }
			  
			  TheaterSeat theaterSeat = new TheaterSeat();
			  theaterSeat.setSeatNo(seatNo);
			  theaterSeat.setSeatType(SeatType.CLASSIC);
			  theaterSeat.setTheater(theater);
			  seatList.add(theaterSeat);
		  }
		  
		  for(int i = 1; i <= noOfPremiumSeats; i++) {
			  String seatNo = Integer.toString(counter) + ch;
			  ch++;
			  fill++;
			  if(fill == noOfSeatsInRow) {
				  fill = 0;
				  counter++;
				  ch = 'A';
			  }
			  TheaterSeat theaterSeat = new TheaterSeat();
			  theaterSeat.setSeatNo(seatNo);
			  theaterSeat.setSeatType(SeatType.PREMIUM);
			  theaterSeat.setTheater(theater);
			  seatList.add(theaterSeat);
		  }
		  
		  theaterRepository.save(theater);
		  return "Theater seats have been added sucessfully";
	  }
}
