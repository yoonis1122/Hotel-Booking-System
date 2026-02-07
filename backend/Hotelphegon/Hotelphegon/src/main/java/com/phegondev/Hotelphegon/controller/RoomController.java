package com.phegondev.Hotelphegon.controller;
import org.springframework.web.multipart.MultipartFile;
import com.phegondev.Hotelphegon.entity.Room;
import com.phegondev.Hotelphegon.repo.RoomRepository;
import com.phegondev.Hotelphegon.service.LocalFileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomRepository roomRepository;
    private final LocalFileStorageService localFileStorageService;

    // ✅ Get all rooms
    @GetMapping
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Room> createRoom(
            @RequestParam("roomType") String roomType,
            @RequestParam("description") String description,
            @RequestParam("roomPrice") double roomPrice,
            @RequestParam("available") boolean available,
            @RequestParam("photo") MultipartFile photo
    ) {
        String photoPath = localFileStorageService.saveImage(photo);

        Room room = new Room();
        room.setRoomType(roomType);
        room.setRoomDescription(description);
        room.setRoomPrice(BigDecimal.valueOf(roomPrice));
        room.setAvailable(available);
        room.setRoomPhotoUrl(photoPath);

        Room saved = roomRepository.save(room);
        return ResponseEntity.ok(saved);
    }


    // ✅ Filter available rooms (optional type + date filter)
    @GetMapping("/available")
    public List<Room> getAvailableRooms(
            @RequestParam(required = false) String roomType,
            @RequestParam(required = false) String checkIn,
            @RequestParam(required = false) String checkOut
    ) {
        if (roomType != null && checkIn != null && checkOut != null) {
            return roomRepository.findAvailableRoomsDateAndTypes(
                    LocalDate.parse(checkIn),
                    LocalDate.parse(checkOut),
                    roomType
            );
        } else if (checkIn != null && checkOut != null) {
            return roomRepository.findAvailableRoomsDateAndTypes(
                    LocalDate.parse(checkIn),
                    LocalDate.parse(checkOut)
            );
        } else {
            return roomRepository.getAllAvailableRooms();
        }
    }
}
