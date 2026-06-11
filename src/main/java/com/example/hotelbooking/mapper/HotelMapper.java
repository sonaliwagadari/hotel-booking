package com.example.hotelbooking.mapper;

import com.example.hotelbooking.dto.HotelRequestDTO;
import com.example.hotelbooking.dto.HotelResponseDTO;
import com.example.hotelbooking.model.Hotel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HotelMapper {

    @Autowired
    private RoomMapper roomMapper;

    public HotelResponseDTO toDTO(Hotel hotel){

        HotelResponseDTO dto = new HotelResponseDTO();

//        dto.setId(dto.getId());
        dto.setName(hotel.getName());
        dto.setLocation(hotel.getLocation());

//        dto.setRooms(hotel.getRooms()
//                .stream()
//                .map(roomMapper :: toDTO)
//                .toList());
        return dto;


    }

    public Hotel toEntity(HotelRequestDTO dto){
        Hotel hotel = new Hotel();

//        hotel.setId(dto.);
        hotel.setName(dto.getName());
        hotel.setLocation(dto.getLocation());

        return hotel;
    }
}
