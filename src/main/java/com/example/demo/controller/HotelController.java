package com.example.demo.controller;

import com.example.demo.model.Booking;
import com.example.demo.model.Customer;
import com.example.demo.model.Room;
import com.example.demo.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotel")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;


    @PostMapping("/customer")
    public Customer addCustomer(@RequestBody Customer customer) {
        return hotelService.addCustomer(customer);
    }


    @GetMapping("/rooms")
    public List<Room> getRooms() {
        return hotelService.getAllRooms();
    }


    @GetMapping("/rooms/available")
    public List<Room> getAvailableRooms() {
        return hotelService.getAvailableRooms();
    }

    @PostMapping("/booking")
    public Booking bookRoom(@RequestBody Booking booking) {
        return hotelService.bookRoom(booking);
    }
}
