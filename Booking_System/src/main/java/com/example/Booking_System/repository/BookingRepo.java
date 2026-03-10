package com.example.Booking_System.repository;

import com.example.Booking_System.entity.Booking;
import com.example.Booking_System.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepo extends JpaRepository<Booking, Long> {
    List<Booking> findByRoomIdAndStatus(Long roomId, BookingStatus status);

    @Query("""
    SELECT b FROM Booking b
    WHERE b.room.id = :roomId
    AND b.status = :status
    AND b.startDate <= :endDate
    AND b.endDate >= :startDate
    """)
    List<Booking> findRoomConflicts(
            Long roomId,
            BookingStatus status,
            LocalDate startDate,
            LocalDate endDate
    );

}
