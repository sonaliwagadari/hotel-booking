package com.example.hotelbooking.mapper;

import com.example.hotelbooking.dto.UserRequestDTO;
import com.example.hotelbooking.dto.UserResponseDTO;
import com.example.hotelbooking.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponseDTO toDTO(User user){

        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());


        return dto;
    }

    public User toEntity(UserRequestDTO dto){

        User user = new User();
        user.setName(dto.getName());

        user.setEmail(dto.getEmail());
        return user;
    }
}
