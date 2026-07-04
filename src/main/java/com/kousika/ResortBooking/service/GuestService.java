package com.kousika.ResortBooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kousika.ResortBooking.entity.Guest;
import com.kousika.ResortBooking.repository.GuestRepository;

@Service
public class GuestService {

    @Autowired
    private GuestRepository guestRepository;

    public Guest addGuest(Guest guest) {
        return guestRepository.save(guest);
    }

    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }

    public Guest getGuestById(Long id) {
        return guestRepository.findById(id).orElse(null);
    }

    public Guest updateGuest(Long id, Guest guest) {

        Guest existingGuest = guestRepository.findById(id).orElse(null);

        if (existingGuest != null) {

            existingGuest.setGuestName(guest.getGuestName());
            existingGuest.setEmail(guest.getEmail());
            existingGuest.setPhone(guest.getPhone());

            return guestRepository.save(existingGuest);
        }

        return null;
    }

    public String deleteGuest(Long id) {

        if (guestRepository.existsById(id)) {

            guestRepository.deleteById(id);
            return "Guest Deleted Successfully";
        }

        return "Guest Not Found";
    }
}