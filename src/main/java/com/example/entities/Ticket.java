package com.example.entities;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Tickets")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Integer ticketId;
	 
	 private Integer totalTicketPrice;
	 
	 private String bookedSeats;
	 
	 @CreationTimestamp
	 private Data bookedAt;
	 
	 @ManyToOne
	 @JoinColumn
	 private Show show;
	 
	 @ManyToOne
	 @JoinColumn
	 private User user;
	
}
