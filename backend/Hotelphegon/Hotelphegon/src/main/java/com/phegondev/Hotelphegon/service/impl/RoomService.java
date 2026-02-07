package com.phegondev.Hotelphegon.service.impl;

import com.phegondev.Hotelphegon.dto.Response;
import com.phegondev.Hotelphegon.dto.RoomDto;
import com.phegondev.Hotelphegon.dto.UserDto;
import com.phegondev.Hotelphegon.entity.Room;
import com.phegondev.Hotelphegon.exception.OurException;
import com.phegondev.Hotelphegon.repo.BookingRepository;
import com.phegondev.Hotelphegon.repo.RoomRepository;
import com.phegondev.Hotelphegon.service.LocalFileStorageService;
import com.phegondev.Hotelphegon.service.interfac.IRoomService;
import com.phegondev.Hotelphegon.utills.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class RoomService implements IRoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private LocalFileStorageService localFileStorageService;

    @Override
    public Response addNewRoom(MultipartFile photo, String roomType, BigDecimal roomPrice, String description) {
        Response response = new Response();
        try {
            String imageUrl = localFileStorageService.saveImage(photo);

            Room room = new Room();
            room.setRoomPhotoUrl(imageUrl);
            room.setRoomType(roomType);
            room.setRoomPrice(roomPrice);
            room.setRoomDescription(description);

            Room savedRoom = roomRepository.save(room);
            RoomDto roomDto = Utils.mapRoomEntityToRoomDto(savedRoom);

            response.setRoom(roomDto);
            response.setMessage("successful");
            response.setStatusCode(200);
            response.setUser(new UserDto());

        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error saving room: " + e.getMessage());
        }
        return response;
    }
    @Override
    public List<String> getAllRoomTypes() {
        return roomRepository.findDistinctRoomTypes();
    }



    @Override
    public Response getAllRooms() {
        Response response = new Response();
        try {
            List<Room> roomList = roomRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
            List<RoomDto> roomDtoList = Utils.mapRoomListEntityToRoomListDto(roomList);

            response.setRoomList(roomDtoList);
            response.setMessage("successful");
            response.setStatusCode(200);
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error getting all rooms: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response deleteRoom(Long roomId) {
        Response response = new Response();
        try {
            roomRepository.findById(roomId).orElseThrow(() -> new OurException("Room not found"));
            roomRepository.deleteById(roomId);

            response.setMessage("successful");
            response.setStatusCode(200);
        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error deleting room: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response updateRoom(Long roomId, String description, String roomType, BigDecimal roomPrice, MultipartFile photo) {
        Response response = new Response();
        try {
            Room room = roomRepository.findById(roomId).orElseThrow(() -> new OurException("Room not found"));

            String imageUrl = null;
            if (photo != null && !photo.isEmpty()) {
                imageUrl = localFileStorageService.saveImage(photo);
            }

            if (roomType != null) room.setRoomType(roomType);
            if (roomPrice != null) room.setRoomPrice(roomPrice);
            if (description != null) room.setRoomDescription(description);
            if (imageUrl != null) room.setRoomPhotoUrl(imageUrl);

            Room updatedRoom = roomRepository.save(room);
            RoomDto roomDto = Utils.mapRoomEntityToRoomDto(updatedRoom);

            response.setRoom(roomDto);
            response.setMessage("successful");
            response.setStatusCode(200);
        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error updating room: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getRoomById(Long roomId) {
        Response response = new Response();
        try {
            Room room = roomRepository.findById(roomId).orElseThrow(() -> new OurException("Room not found"));
            RoomDto roomDto = Utils.mapRoomEntityToRoomDto(room);

            response.setRoom(roomDto);
            response.setMessage("successful");
            response.setStatusCode(200);
        } catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error getting room by ID: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getAvailableRoomDateAndType(LocalDate checkInDate, LocalDate checkOutDate) {
        Response response = new Response();
        try {
            List<Room> availableRooms = roomRepository.findAvailableRoomsDateAndTypes(checkInDate, checkOutDate);
            List<RoomDto> roomDtoList = Utils.mapRoomListEntityToRoomListDto(availableRooms);

            response.setRoomList(roomDtoList);
            response.setMessage("successful");
            response.setStatusCode(200);
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error getting available rooms: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getAllAvailableRooms() {
        Response response = new Response();
        try {
            List<Room> roomList = roomRepository.getAllAvailableRooms();
            List<RoomDto> roomDtoList = Utils.mapRoomListEntityToRoomListDto(roomList);

            response.setRoomList(roomDtoList);
            response.setMessage("successful");
            response.setStatusCode(200);
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Error getting all available rooms: " + e.getMessage());
        }
        return response;
    }
}
