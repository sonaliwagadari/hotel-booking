package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.HotelRequestDTO;
import com.example.hotelbooking.dto.HotelResponseDTO;
import com.example.hotelbooking.mapper.HotelMapper;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.repo.HotelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelService{

    @Autowired
    private HotelMapper hotelMapper;

    @Autowired
    private HotelRepo hotelRepo;

    @Override
    public HotelResponseDTO createHotel(HotelRequestDTO dto) {
        Hotel hotel = hotelMapper.toEntity(dto);
        return hotelMapper.toDTO(hotelRepo.save(hotel));
    }

    @Override
    public List<HotelResponseDTO> getAllHotels() {
       return hotelRepo.findAll()
               .stream()
               .map(hotelMapper :: toDTO)
               .toList();
    }

    @Override
    public HotelResponseDTO getHotelById(Long hotelId) {
        Hotel hotel = hotelRepo.findById(hotelId).orElseThrow(() -> new RuntimeException("hotel not found"));
        return hotelMapper.toDTO(hotel);
    }
}
