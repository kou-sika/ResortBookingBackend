package com.kousika.ResortBooking.repository;

import com.kousika.ResortBooking.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}