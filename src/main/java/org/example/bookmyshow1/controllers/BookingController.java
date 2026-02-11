package org.example.bookmyshow1.controllers;

import org.example.bookmyshow1.dtos.CreateBookingRequestDto;
import org.example.bookmyshow1.dtos.CreateBookingResponseDto;
import org.example.bookmyshow1.dtos.ResponseStatus;
import org.example.bookmyshow1.exceptions.ShowNotFoundException;
import org.example.bookmyshow1.exceptions.UserNotFoundException;
import org.example.bookmyshow1.models.Booking;
import org.example.bookmyshow1.services.BookingService;
import org.springframework.stereotype.Controller;

@Controller
public class BookingController {

    private BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    public CreateBookingResponseDto createBooking(CreateBookingRequestDto requestDto) throws UserNotFoundException, ShowNotFoundException {
        CreateBookingResponseDto responseDto = new CreateBookingResponseDto();

        try {
            // call the booking service to create a booking
            Booking booking = bookingService.createBooking(requestDto.getUserId(),
                    requestDto.getShowSeatIds(),
                    requestDto.getShowId());

            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
            responseDto.setBookingId(booking.getId());
        } catch (Exception e) {
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }

        return responseDto;
    }

}
