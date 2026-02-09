package org.example.bookmyshow1.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Seat extends BaseModel {
    private String seatNumber;
    private SeatType seatType;
    //Why we have taken rowNumber and columnNumber - Do you guys see matrix while booking seat ?
    //So if we have these values, it will be easy to display on screen that number of rows in particular
    //column and so on
    private Integer rowNumber;
    private Integer columnNumber;

}
