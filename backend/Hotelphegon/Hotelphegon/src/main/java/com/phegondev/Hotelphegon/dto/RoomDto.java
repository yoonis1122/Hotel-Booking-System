package com.phegondev.Hotelphegon.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoomDto {

    private Long id;
    private String roomTye;
    private BigDecimal roomPrice;
    private String roomPhotoUrl;
    private String roomDescription;

    private List<BookingDTO> bookings;
}
