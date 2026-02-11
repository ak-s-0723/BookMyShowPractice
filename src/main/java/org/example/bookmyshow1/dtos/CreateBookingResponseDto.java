package org.example.bookmyshow1.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateBookingResponseDto {
    private Long bookingId;
    private ResponseStatus responseStatus;
}
