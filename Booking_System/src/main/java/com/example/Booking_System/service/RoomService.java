package com.example.Booking_System.service;

import com.example.Booking_System.dto.RoomRequestDto;
import com.example.Booking_System.dto.RoomResponseDto;

import java.util.List;

public interface RoomService {
    RoomResponseDto createRoom(RoomRequestDto roomRequestDto);
    RoomResponseDto getRoomById(Long id);
    List<RoomResponseDto> getAllRooms();
}
