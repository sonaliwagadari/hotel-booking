package com.example.hotelbooking.dto;

import lombok.Data;

import java.util.List;

@Data
public class HotelResponseDTO {

    private Long id;
    private String name;
    private String location;

    private List<RoomResponseDTO> rooms;
}
