package com.example.hotelbooking.mapper;

import com.example.hotelbooking.dto.RoomRequestDTO;
import com.example.hotelbooking.dto.RoomResponseDTO;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Room;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
public class RoomMapper {

    public RoomResponseDTO toDTO(Room room){

        RoomResponseDTO dto = new RoomResponseDTO();

        dto.setId(room.getId());
        dto.setRoomNumber(room.getRoomNumber());
        dto.setType(room.getType().name());
        dto.setPrice(room.getPrice());
        dto.setHotelId(room.getId());

        return dto;

    }

    public Room toEntity(RoomRequestDTO dto, Hotel hotel){
        Room room = new Room();

        room.setRoomNumber(dto.getRoomNumber());
        room.setPrice(dto.getPrice());
        room.setType(Room.RoomType.valueOf(dto.getType().toUpperCase()));

        room.setHotel(hotel);

        return room;
    }
}
