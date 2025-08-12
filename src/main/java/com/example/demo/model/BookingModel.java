package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BookingModel {

	@Id
	@GeneratedValue
	
	private UUID bookingId;
	private UUID userId;  
    private UUID roomId;
    private LocalDateTime check_in;
    private LocalDateTime check_out;
    private String status;
  
   
	public BookingModel() {
		super();
	}


	public BookingModel(UUID bookingId, UUID userId, UUID roomId, LocalDateTime check_in, LocalDateTime check_out,
			String status) {
		super();
		this.bookingId = bookingId;
		this.userId = userId;
		this.roomId = roomId;
		this.check_in = check_in;
		this.check_out = check_out;
		this.status = status;
	}


	public UUID getBookingId() {
		return bookingId;
	}


	public void setBookingId(UUID bookingId) {
		this.bookingId = bookingId;
	}


	public UUID getUserId() {
		return userId;
	}


	public void setUserId(UUID userId) {
		this.userId = userId;
	}


	public UUID getRoomId() {
		return roomId;
	}


	public void setRoomId(UUID roomId) {
		this.roomId = roomId;
	}


	public LocalDateTime getCheck_in() {
		return check_in;
	}


	public void setCheck_in(LocalDateTime check_in) {
		this.check_in = check_in;
	}


	public LocalDateTime getCheck_out() {
		return check_out;
	}


	public void setCheck_out(LocalDateTime check_out) {
		this.check_out = check_out;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}
	
    
}
