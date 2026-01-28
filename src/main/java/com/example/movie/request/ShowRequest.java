package com.example.movie.request;



import java.sql.Time;
import java.util.Date;

import lombok.Data;

@Data
public class ShowRequest {
      private  Time showStartTime;
      private Date showDate;
      private Integer theaterId;
      private Integer movieId;
}
