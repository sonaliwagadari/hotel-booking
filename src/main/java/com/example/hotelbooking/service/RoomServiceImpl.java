package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.RoomRequestDTO;
import com.example.hotelbooking.dto.RoomResponseDTO;
import com.example.hotelbooking.mapper.RoomMapper;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Room;
import com.example.hotelbooking.repo.HotelRepo;
import com.example.hotelbooking.repo.RoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService{

    @Autowired
    private HotelRepo hotelRepo;

    @Autowired
    private RoomRepo roomRepo;

    @Autowired
    private RoomMapper roomMapper;

    @Override
    public RoomResponseDTO addRooms(RoomRequestDTO dto) {

        Hotel hotel = hotelRepo.findById(dto.getHotelId()).orElseThrow(() -> new RuntimeException("Hotel not found"));
        Room room = roomMapper.toEntity(dto, hotel);
        room.setHotel(hotel);

        Room savedRoom = roomRepo.save(room);
        return roomMapper.toDTO(room);
    }

    @Override
    public List<RoomResponseDTO> getRoomsByHotel(Long hotelId) {
        return roomRepo.findById(hotelId)
                .stream()
                .map(roomMapper :: toDTO)
                .toList();

    }
}
