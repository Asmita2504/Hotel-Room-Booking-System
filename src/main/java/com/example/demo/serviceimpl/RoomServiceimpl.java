package com.example.demo.serviceimpl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.RoomModel;
import com.example.demo.repository.RoomRepository;
import com.example.demo.service.RoomService;

@Service
public class RoomServiceimpl implements RoomService{
	
	@Autowired
	RoomRepository roomRepository;

	@Override
	public List<RoomModel> getAllRooms() {
		// TODO Auto-generated method stub
		return this.roomRepository.findAll();
	}

	@Override
	public List<RoomModel> getAvailableRooms() {
		// TODO Auto-generated method stub
		return this.roomRepository.findByIsBookedFalse();
	}

	@Override
	public RoomModel addRoom(RoomModel roomModel) {
		// TODO Auto-generated method stub
		return this.roomRepository.save(roomModel);
	}

	@Override
	public RoomModel updateRoom(UUID room_Id, RoomModel roomModel) {
		// TODO Auto-generated method stub
		RoomModel existingRoom = roomRepository.findById(room_Id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        existingRoom.setRoom_no(roomModel.getRoom_no());
        existingRoom.setLocation(roomModel.getLocation());
        existingRoom.setPrice(roomModel.getPrice());
        existingRoom.setBooked(roomModel.isBooked());

        return roomRepository.save(existingRoom);
    }

	@Override
	public void deleteRoom(UUID room_Id) {
		// TODO Auto-generated method stub
		 if (!roomRepository.existsById(room_Id)) {
	            throw new RuntimeException("Room not found");
	        }
	        roomRepository.deleteById(room_Id);
	    }
	}
	

	

