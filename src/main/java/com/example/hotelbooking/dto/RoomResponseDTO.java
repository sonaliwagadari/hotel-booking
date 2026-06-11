package com.example.hotelbooking.dto;

import lombok.Data;

@Data
public class RoomResponseDTO {

    private Long id;
    private String roomNumber;
    private String type;
    private double price;
    private Long hotelId;
}
