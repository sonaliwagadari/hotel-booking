package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.UserRequestDTO;
import com.example.hotelbooking.dto.UserResponseDTO;
import com.example.hotelbooking.mapper.UserMapper;
import com.example.hotelbooking.model.User;
import com.example.hotelbooking.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserResponseDTO createUser(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
//        user.setPassword(dto.getPassword());
        return userMapper.toDTO(userRepo.save(user));
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(userMapper :: toDTO)
                .toList();
    }
}
