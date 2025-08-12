package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import com.example.demo.model.RoomModel;

public interface RoomService {

	 List<RoomModel> getAllRooms();

	List<RoomModel> getAvailableRooms();

	RoomModel addRoom(RoomModel roomModel);

	RoomModel updateRoom(UUID room_Id, RoomModel roomModel);

	void deleteRoom(UUID room_Id);

}
