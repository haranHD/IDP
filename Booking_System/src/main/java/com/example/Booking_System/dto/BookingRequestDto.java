package com.example.Booking_System.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingRequestDto {

    @NotNull(message = "User ID is required")
    private Long userId;
    @NotNull(message = "Room ID is required")
    private Long roomId;
    @NotNull(message = "Start date is required")
    @FutureOrPresent(message = "Sart date must be today or future")
    private LocalDate startDate;
    @NotNull(message = "End date is required")
    private LocalDate endDate;
}
