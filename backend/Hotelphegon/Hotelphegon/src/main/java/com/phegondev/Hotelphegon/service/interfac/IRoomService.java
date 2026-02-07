package com.phegondev.Hotelphegon.service.interfac;

import com.phegondev.Hotelphegon.dto.Response;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IRoomService {
    Response addNewRoom(MultipartFile photo, String roomType, BigDecimal roomPrice, String description);

    // ✅ Saxaad ku tahay inaad isticmaalto List<String>
    List<String> getAllRoomTypes();

    Response getAllRooms();
    Response deleteRoom(Long roomId);
    Response updateRoom(Long roomId, String description, String roomType, BigDecimal roomPrice, MultipartFile photo);
    Response getRoomById(Long roomId);
    Response getAvailableRoomDateAndType(LocalDate checkInDate, LocalDate checkOutDate);
    Response getAllAvailableRooms();
}
