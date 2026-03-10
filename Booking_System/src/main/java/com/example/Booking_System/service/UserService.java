package com.example.Booking_System.service;

import com.example.Booking_System.dto.UserRequestDto;
import com.example.Booking_System.entity.User;

import java.util.List;

public interface UserService {
    User createUser(UserRequestDto userRequestDto);
    User getUserById(Long id);
    List<User> getAllUsers();
}
