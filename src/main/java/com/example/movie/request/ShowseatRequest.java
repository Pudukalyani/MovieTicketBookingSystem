package com.example.movie.request;

import lombok.Data;

@Data
public class ShowseatRequest {
           private Integer showId;
           private Integer priceOfPremimumSeat;
           private Integer priceOfClassicSeat;
}
