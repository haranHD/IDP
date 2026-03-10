package com.example.Booking_System.service;

import com.example.Booking_System.dto.RoomRequestDto;
import com.example.Booking_System.dto.RoomResponseDto;
import com.example.Booking_System.entity.Room;
import com.example.Booking_System.exception.ResourceNotFoundException;
import com.example.Booking_System.repository.RoomRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService{
    private final RoomRepo roomRepository;

    public RoomServiceImpl(RoomRepo roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public RoomResponseDto createRoom(RoomRequestDto roomRequestDto) {
        Room room = new Room();
        room.setRoomNumber(roomRequestDto.getRoomNumber());
        room.setCapacity(roomRequestDto.getCapacity());
        room.setAvailable(roomRequestDto.getAvailable());

        return mapToResponse(roomRepository.save(room));
    }

    @Override
    public RoomResponseDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + id));
        return mapToResponse(room);
    }

    @Override
    public List<RoomResponseDto> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private RoomResponseDto mapToResponse(Room room) {
        return new RoomResponseDto(
                room.getId(),
                room.getRoomNumber(),
                room.getCapacity(),
                room.getAvailable()
        );
    }
}
