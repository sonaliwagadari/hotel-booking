package com.example.hotelbooking.controller;

import com.example.hotelbooking.dto.RoomRequestDTO;
import com.example.hotelbooking.dto.RoomResponseDTO;
import com.example.hotelbooking.service.HotelServiceImpl;
import com.example.hotelbooking.service.RoomServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    private RoomServiceImpl roomService;

    @Autowired
    private HotelServiceImpl hotelService;

    @PostMapping
    public ResponseEntity<RoomResponseDTO> addRooms(@RequestBody RoomRequestDTO dto){
        return ResponseEntity.ok(roomService.addRooms(dto));
    }

    public ResponseEntity<List<RoomResponseDTO>> getRoomsByHotel(@PathVariable Long hotelId){
        return ResponseEntity.ok(roomService.getRoomsByHotel(hotelId));
    }


}
