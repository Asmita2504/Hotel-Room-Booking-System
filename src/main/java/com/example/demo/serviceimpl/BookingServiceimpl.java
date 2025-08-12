package com.example.demo.serviceimpl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.BookingModel;
import com.example.demo.repository.BookingRepository;
import com.example.demo.service.BookingService;

@Service
public class BookingServiceimpl implements BookingService{
	
	@Autowired
	BookingRepository bookingRepository;

	@Override
	public BookingModel bookRoom (BookingModel bookingModel) {
		// TODO Auto-generated method stub
		 bookingModel.setStatus("BOOKED");
	        return bookingRepository.save(bookingModel);
	}

	

	@Override
	public List<BookingModel> getBookingsByUser(UUID userId) {
		// TODO Auto-generated method stub
		return this.bookingRepository.findByuserId(userId);
	}



	@Override
	public void cancelBooking(UUID booking_Id) {
		// TODO Auto-generated method stub
		BookingModel booking = bookingRepository.findById(booking_Id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }



	@Override
	public List<BookingModel> getAllBookings() {
		// TODO Auto-generated method stub
		return this.bookingRepository.findAll();
	}
	}

	

