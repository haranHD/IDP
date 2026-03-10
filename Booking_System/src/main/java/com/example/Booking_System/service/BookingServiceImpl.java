package com.example.Booking_System.service;

import com.example.Booking_System.dto.BookingRequestDto;
import com.example.Booking_System.dto.BookingResponseDto;
import com.example.Booking_System.entity.Booking;
import com.example.Booking_System.entity.Room;
import com.example.Booking_System.entity.User;
import com.example.Booking_System.enums.BookingStatus;
import com.example.Booking_System.exception.BookingConflictException;
import com.example.Booking_System.exception.InvalidBookingException;
import com.example.Booking_System.exception.ResourceNotFoundException;
import com.example.Booking_System.repository.BookingRepo;
import com.example.Booking_System.repository.RoomRepo;
import com.example.Booking_System.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepo bookingRepo;
    private final UserRepo userRepository;
    private final RoomRepo roomRepository;

    public BookingServiceImpl(BookingRepo bookingRepo,
                              UserRepo userRepository,
                              RoomRepo roomRepository) {
        this.bookingRepo = bookingRepo;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
    }

    @Override
    public BookingResponseDto createBooking(BookingRequestDto requestDto) {

        if (requestDto.getStartDate().isAfter(requestDto.getEndDate())) {
            throw new InvalidBookingException("Start date must be before or equal to end date");
        }

        User user = userRepository.findById(requestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + requestDto.getUserId()));

        Room room = roomRepository.findById(requestDto.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room not found with ID: " + requestDto.getRoomId()));

        if (!room.getAvailable()) {
            throw new InvalidBookingException("Room is not available for booking");
        }

        List<Booking> conflicts = bookingRepo.findRoomConflicts(
                room.getId(),
                BookingStatus.ACTIVE,
                requestDto.getStartDate(),
                requestDto.getEndDate()
        );

        if (!conflicts.isEmpty()) {
            throw new BookingConflictException("Room already booked for selected dates");
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoom(room);
        booking.setStartDate(requestDto.getStartDate());
        booking.setEndDate(requestDto.getEndDate());
        booking.setStatus(BookingStatus.ACTIVE);

        Booking savedBooking = bookingRepo.save(booking);

        return mapToResponse(savedBooking);
    }

    @Override
    public BookingResponseDto getBookingById(Long bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Booking not found with ID: " + bookingId));

        return mapToResponse(booking);
    }

    @Override
    public List<BookingResponseDto> getAllBookings() {
        return bookingRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public BookingResponseDto cancelBooking(Long bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Booking not found with ID: " + bookingId));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new InvalidBookingException("Booking is already cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        Booking updatedBooking = bookingRepo.save(booking);

        return mapToResponse(updatedBooking);
    }
    @Override
    public boolean checkRoomAvailability(Long roomId, java.time.LocalDate startDate, java.time.LocalDate endDate) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: " + roomId));

        if (!room.getAvailable()) {
            return false;
        }

        List<Booking> conflicts = bookingRepo.findRoomConflicts(
                roomId,
                BookingStatus.ACTIVE,
                startDate,
                endDate
        );

        return conflicts.isEmpty();
    }

    private BookingResponseDto mapToResponse(Booking booking) {
        return new BookingResponseDto(
                booking.getId(),
                booking.getUser().getId(),
                booking.getUser().getName(),
                booking.getRoom().getId(),
                booking.getRoom().getRoomNumber(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );

    }
}
