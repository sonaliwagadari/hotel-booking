package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.HotelRequestDTO;
import com.example.hotelbooking.dto.HotelResponseDTO;

import java.util.List;

public interface HotelService {

    HotelResponseDTO createHotel(HotelRequestDTO dto);
    List<HotelResponseDTO> getAllHotels();
    HotelResponseDTO getHotelById(Long hotelId);
}
