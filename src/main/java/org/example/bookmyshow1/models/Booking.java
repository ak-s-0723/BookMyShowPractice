package org.example.bookmyshow1.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Setter
@Getter
public class Booking extends BaseModel {
    private User user;
    private Show show;
    private int amount;
    private List<Payment> payments;
    private Date bookingDate;
    private List<ShowSeat> bookedSeats;
    private BookingStatus status;
}
