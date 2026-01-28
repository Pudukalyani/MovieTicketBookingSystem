package com.example.movie.request;



import java.sql.Date;

import lombok.Data;

@Data
public class ShowTimingRequest {
           private Date date;
           private Integer theaterId;
           private Integer movieId;
}
