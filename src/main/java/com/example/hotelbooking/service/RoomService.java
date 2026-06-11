package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.RoomRequestDTO;
import com.example.hotelbooking.dto.RoomResponseDTO;

import java.util.List;

public interface RoomService {

    RoomResponseDTO addRooms(RoomRequestDTO dto);
    List<RoomResponseDTO> getRoomsByHotel(Long hotelId);
}
