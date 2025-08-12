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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.RoomModel;
import com.example.demo.service.RoomService;

@RestController
//@CrossOrigin("*")
public class RoomController {
	
	@Autowired
	RoomService roomService;
	
	@GetMapping("/rooms")
    public ResponseEntity<List<RoomModel>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }
	@GetMapping("/rooms/available")
    public ResponseEntity<List<RoomModel>> getAvailableRooms() {
        return ResponseEntity.ok(roomService.getAvailableRooms());
    }
	
	@PostMapping("/createRooms")
    public ResponseEntity<RoomModel> addRoom(@RequestBody RoomModel roomModel) {
        return ResponseEntity.ok(roomService.addRoom(roomModel));
    }
	
	@PutMapping("/rooms/{room_Id}")
    public ResponseEntity<RoomModel> updateRoom(@PathVariable UUID room_Id, @RequestBody RoomModel roomModel) {
        return ResponseEntity.ok(roomService.updateRoom(room_Id, roomModel));
    }
	@DeleteMapping("/room/{room_Id}")
    public ResponseEntity<String> deleteRoom(@PathVariable UUID room_Id) {
        roomService.deleteRoom(room_Id);
        return ResponseEntity.ok("Room deleted successfully");
    }
}


