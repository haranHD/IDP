package com.example.Booking_System.service;

import com.example.Booking_System.dto.BookingRequestDto;
import com.example.Booking_System.dto.BookingResponseDto;

import java.util.List;

public interface BookingService {
    BookingResponseDto createBooking(BookingRequestDto requestDto);
    BookingResponseDto getBookingById(Long bookingId);
    List<BookingResponseDto> getAllBookings();
    BookingResponseDto cancelBooking(Long bookingId);
    boolean checkRoomAvailability(Long roomId, java.time.LocalDate startDate, java.time.LocalDate endDate);

}
