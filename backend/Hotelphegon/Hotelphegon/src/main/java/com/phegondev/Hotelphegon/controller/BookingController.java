package com.phegondev.Hotelphegon.controller;

import com.phegondev.Hotelphegon.entity.Booking;
import com.phegondev.Hotelphegon.entity.Room;
import com.phegondev.Hotelphegon.entity.User;
import com.phegondev.Hotelphegon.repo.BookingRepository;
import com.phegondev.Hotelphegon.repo.RoomRepository;
import com.phegondev.Hotelphegon.repo.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    @PostMapping("/book")
    public ResponseEntity<?> bookRoom(
            @RequestParam Long roomId,
            @RequestParam String checkIn,
            @RequestParam String checkOut,
            @RequestParam int numGuests,
            HttpServletRequest request
    ) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();

        Room room = roomRepository.findById(roomId).orElseThrow();

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setUser(user);
        booking.setCheckInDate(LocalDate.parse(checkIn));
        booking.setCheckOutDate(LocalDate.parse(checkOut));
        booking.setNumGuests(numGuests);
        booking.setConfirmationCode(UUID.randomUUID().toString());

        Booking saved = bookingRepository.save(booking);

        return ResponseEntity.ok(saved);
    }
}
