package com.kousika.ResortBooking.service;

import com.kousika.ResortBooking.dto.BookingRequest;
import com.kousika.ResortBooking.entity.Booking;
import com.kousika.ResortBooking.entity.Guest;
import com.kousika.ResortBooking.entity.Room;
import com.kousika.ResortBooking.repository.BookingRepository;
import com.kousika.ResortBooking.repository.GuestRepository;
import com.kousika.ResortBooking.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private RoomRepository roomRepository;

    // CREATE BOOKING
    @Transactional
    public String createBooking(BookingRequest request) {

        Guest guest = guestRepository.findById(request.getGuestId())
                .orElseThrow(() -> new RuntimeException("Guest not found"));

        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        if (!room.isAvailable()) {
            throw new RuntimeException("Room already booked");
        }

        room.setAvailable(false);
        roomRepository.save(room);

        Booking booking = new Booking();
        booking.setGuest(guest);
        booking.setRoom(room);
        booking.setCheckInDate(request.getCheckInDate());
        booking.setCheckOutDate(request.getCheckOutDate());

        bookingRepository.save(booking);

        return "Booking Successful";
    }

    // GET ALL
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // GET BY ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    // DELETE BOOKING
    public String deleteBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Room room = booking.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);

        bookingRepository.deleteById(id);

        return "Booking Cancelled Successfully";
    }
}