package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.UserRequestDTO;
import com.example.hotelbooking.dto.UserResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {

    UserResponseDTO createUser(UserRequestDTO dto);
    List<UserResponseDTO> getAllUsers();

}
