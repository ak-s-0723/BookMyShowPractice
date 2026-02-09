package org.example.bookmyshow1.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ShowSeat extends BaseModel {
    private Seat seat;
    private ShowSeatStatus showSeatStatus;
    private Show show;
}
