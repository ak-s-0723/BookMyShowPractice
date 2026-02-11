package org.example.bookmyshow1.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CreateBookingRequestDto {
    private Long userId;
    private Long showId; // can be skipped as we can extract this from the showSeatids
    private List<Long> showSeatIds;
}
