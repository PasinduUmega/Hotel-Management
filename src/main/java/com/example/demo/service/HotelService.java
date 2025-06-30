package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Customer;
import com.example.demo.model.Room;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final CustomerRepository customerRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;


    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }


    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }


    public List<Room> getAvailableRooms() {
        return roomRepository.findAll()
                .stream()
                .filter(Room::isAvailable)
                .toList();
    }


    public Booking bookRoom(Booking booking) {
        Room room = booking.getRoom();
        Optional<Room> optionalRoom = roomRepository.findById(room.getId());

        if (optionalRoom.isPresent() && optionalRoom.get().isAvailable()) {
            Room roomToUpdate = optionalRoom.get();
            roomToUpdate.setAvailable(false);
            roomRepository.save(roomToUpdate);
            booking.setRoom(roomToUpdate);
            return bookingRepository.save(booking);
        } else {
            throw new IllegalStateException("Room is not available for booking.");
        }
    }
}


