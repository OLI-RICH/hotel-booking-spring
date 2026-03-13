package com.exemple.hotelbooking.controller;

import com.exemple.hotelbooking.model.Booking;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    
    private final List<Booking> bookings = new ArrayList<>();

    
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookings;
    }

    
    @PostMapping
    public ResponseEntity<List<Booking>> createBooking(@RequestBody Booking newBooking) {
        
        if (newBooking.getRoomNumber() < 1 || newBooking.getRoomNumber() > 9) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(null); 
        }

        
        boolean isRoomAvailable = bookings.stream()
                .noneMatch(booking ->
                        booking.getRoomNumber() == newBooking.getRoomNumber() &&
                                booking.getBookingDate().equals(newBooking.getBookingDate())
                );

        if (!isRoomAvailable) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(null); 
        }

        
        bookings.add(newBooking);

        
        return ResponseEntity.ok(bookings);
    }
}