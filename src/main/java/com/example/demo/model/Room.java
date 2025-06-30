package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CUSTOMER_ID")
    private Long id;
    @Column(name = "ROOM_NUMBER")
    private String roomNumber;
    @Column(name = "TYPE")
    private String type;
    @Column(name = "PRICE")
    private double price;
    @Column(name = "AVAILABLE")
    private boolean available;
}
