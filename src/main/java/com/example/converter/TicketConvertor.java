package com.example.converter;



public class TicketConvertor {
     public static TicketResponse returnTicket(Show show, Tikcet ticket) {
    	 TicketResponse ticketResponseDto = TicketResponse.builder()
    			 .bookedSeats(ticket.getBookedSeats())
    			 .address(show.getTheater().getAddress())
    			 .movieName(show.getTheater().getName())
    			 .date(show.getDate())
    			 .time(show.getTime())
    			 .totalPrice(ticket.getTotalTicketPrice())
    			 .build();
    	 return ticketResponseDto;
     }
}
