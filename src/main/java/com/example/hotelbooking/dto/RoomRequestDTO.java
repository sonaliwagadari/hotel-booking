package com.example.hotelbooking.dto;

import lombok.Data;

@Data
public class RoomRequestDTO {


    private String roomNumber;
    private String type;
    private double price;
    private Long hotelId;
}
