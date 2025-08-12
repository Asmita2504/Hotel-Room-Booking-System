package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.BookingModel;
import com.example.demo.service.BookingService;

@RestController
//@CrossOrigin("*")
public class BookingController {
	
	@Autowired
	BookingService bookingService;
	
	@PostMapping("/bookRoom")
    public ResponseEntity<BookingModel> bookRoom(@RequestBody BookingModel bookingModel) {
        return ResponseEntity.ok(bookingService.bookRoom(bookingModel));
    }
	@GetMapping("/bookings/user/{user_Id}")
    public ResponseEntity<List<BookingModel>> getUserBookings(@PathVariable UUID user_Id) {
        return ResponseEntity.ok(bookingService.getBookingsByUser(user_Id));
    }
	
	@DeleteMapping("/bookings/{booking_Id}")
    public ResponseEntity<String> cancelBooking(@PathVariable UUID booking_Id) {
        bookingService.cancelBooking(booking_Id);
        return ResponseEntity.ok("Booking cancelled");
    }
	
	@GetMapping("/bookings")
    public ResponseEntity<List<BookingModel>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }


}
