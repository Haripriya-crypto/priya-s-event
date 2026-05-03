package com.example.priyas_event.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.priyas_event.entity.Booking;
import com.example.priyas_event.repository.BookingRepository;

@RestController
@RequestMapping("/api/bookings")
// This is critical for allowing the HTML page (running on a different port/domain) 
// to send requests to this API.
@CrossOrigin(origins = "http://localhost:9090") // Use the actual domain/port the frontend is served from
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    // POST request handler to create a new booking
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        
        // Add a server-side timestamp for the booking
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        booking.setBookingDate(now);

        // Save the booking object to the MySQL database
        Booking savedBooking = bookingRepository.save(booking);

        // Return the saved object and a 201 Created status
        return new ResponseEntity<>(savedBooking, HttpStatus.CREATED);
    }
    
    // Optional: GET request to view all bookings
    @GetMapping
    public ResponseEntity<Iterable<Booking>> getAllBookings() {
        return new ResponseEntity<>(bookingRepository.findAll(), HttpStatus.OK);
    }
}