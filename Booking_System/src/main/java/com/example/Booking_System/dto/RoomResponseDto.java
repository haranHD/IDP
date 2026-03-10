package com.example.Booking_System.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomResponseDto {
    private Long id;
    private String roomNumber;
    private Integer capacity;
    private Boolean available;
}
