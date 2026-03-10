package com.example.Booking_System.repository;

import com.example.Booking_System.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepo extends JpaRepository<Room, Long> {
}
