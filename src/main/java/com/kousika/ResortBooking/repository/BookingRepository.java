package com.kousika.ResortBooking.repository;

import com.kousika.ResortBooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}