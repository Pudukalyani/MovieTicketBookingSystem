package com.example.movie.request;

import lombok.Data;

@Data
public class TheaterSeatRequest {
      private String address;
      private Integer noofSeatInRow;
      private Integer noofPremiumSeat;
      private Integer noOfClassicSeat;
}
