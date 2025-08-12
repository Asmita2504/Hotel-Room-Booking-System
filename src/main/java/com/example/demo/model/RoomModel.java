package com.example.demo.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class RoomModel {
	@Id
	@GeneratedValue
	
	private UUID room_Id;
    private String room_no;
    private String location;
    private BigDecimal price;
    private boolean isBooked;
	public RoomModel() {
		super();
	}
	public RoomModel(UUID room_Id, String room_no, String location, BigDecimal price, boolean isBooked) {
		super();
		this.room_Id = room_Id;
		this.room_no = room_no;
		this.location = location;
		this.price = price;
		this.isBooked = isBooked;
	}
	public UUID getRoom_Id() {
		return room_Id;
	}
	public void setRoom_Id(UUID room_Id) {
		this.room_Id = room_Id;
	}
	public String getRoom_no() {
		return room_no;
	}
	public void setRoom_no(String room_no) {
		this.room_no = room_no;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public boolean isBooked() {
		return isBooked;
	}
	public void setBooked(boolean isBooked) {
		this.isBooked = isBooked;
	}
    
    


}
