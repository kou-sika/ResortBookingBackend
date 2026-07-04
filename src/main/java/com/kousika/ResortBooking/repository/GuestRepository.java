package com.kousika.ResortBooking.repository;

import com.kousika.ResortBooking.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}