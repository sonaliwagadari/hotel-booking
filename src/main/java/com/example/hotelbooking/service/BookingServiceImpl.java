package com.example.hotelbooking.service;

import com.example.hotelbooking.dto.BookingRequestDTO;
import com.example.hotelbooking.dto.BookingResponseDTO;
import com.example.hotelbooking.dto.UserRequestDTO;
import com.example.hotelbooking.dto.UserResponseDTO;
import com.example.hotelbooking.mapper.BookingMapper;
import com.example.hotelbooking.mapper.UserMapper;
import com.example.hotelbooking.model.Booking;
import com.example.hotelbooking.model.Room;
import com.example.hotelbooking.model.User;
import com.example.hotelbooking.repo.BookingRepo;
import com.example.hotelbooking.repo.RoomRepo;
import com.example.hotelbooking.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService{

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private RoomRepo roomRepo;

    @Autowired
    private BookingMapper bookingMapper;


    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {
        // 1. Fetch User
        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Fetch Room
        Room room = roomRepo.findById(dto.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        // 3. Check availability 🔥
        boolean isBooked = bookingRepo.existsByRoomAndDateOverlap(
                dto.getRoomId(),
                dto.getCheckInDate(),
                dto.getCheckOutDate()
        );

        if (isBooked) {
            throw new RuntimeException("Room already booked for selected dates");
        }

        // 4. Convert DTO → Entity
        Booking booking = bookingMapper.toEntity(dto, user, room);

        // 5. Calculate price 💰
        long days = ChronoUnit.DAYS.between(
                dto.getCheckInDate(),
                dto.getCheckOutDate()
        );

        double total = days * room.getPrice();
        booking.setTotalPrice(total);

        // 6. Save
        return bookingMapper.toDTO(bookingRepo.save(booking));
    }

    @Override
    public List<BookingResponseDTO> getBookingByUser(Long userId) {

        return bookingRepo.findByUserId(userId)
                .stream()
                .map(bookingMapper::toDTO)
                .toList();
    }
}
