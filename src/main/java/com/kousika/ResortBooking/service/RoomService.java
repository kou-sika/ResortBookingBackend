package com.kousika.ResortBooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kousika.ResortBooking.entity.Room;
import com.kousika.ResortBooking.repository.RoomRepository;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    // for Added a room 
    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }

    // Get All Rooms
    //http://localhost:8080/rooms
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // Get Room By Id
   // http://localhost:8080/rooms/id
    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    // Update Room
    //http://localhost:8080/rooms/id
    public Room updateRoom(Long id, Room room) {
        Room existingRoom = roomRepository.findById(id).orElse(null);

        if (existingRoom != null) {
            existingRoom.setRoomNumber(room.getRoomNumber());
            existingRoom.setRoomType(room.getRoomType());
            existingRoom.setPrice(room.getPrice());
            existingRoom.setAvailable(room.isAvailable());

            return roomRepository.save(existingRoom);
        }

        return null;
    }
    //delete a room
   // http://localhost:8080/rooms/4
    public String deleteRoom(Long id) {

        if (roomRepository.existsById(id)) {
            roomRepository.deleteById(id);
            return "Room Deleted Successfully";
        }

        return "Room Not Found";
    }
}