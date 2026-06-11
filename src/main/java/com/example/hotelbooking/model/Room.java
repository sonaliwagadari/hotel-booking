package com.example.hotelbooking.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String roomNumber;
    public enum RoomType {
        STANDARD,
        DELUXE,
        SUITE
    }
    @Enumerated(EnumType.STRING)
    private RoomType type;
    private double price;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    private Hotel hotel;

}
