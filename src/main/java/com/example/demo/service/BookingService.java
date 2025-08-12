package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import com.example.demo.model.BookingModel;

public interface BookingService {

	BookingModel bookRoom(BookingModel bookingModel);


	List<BookingModel> getBookingsByUser(UUID userId);


	void cancelBooking(UUID booking_Id);


	List<BookingModel> getAllBookings();

}
