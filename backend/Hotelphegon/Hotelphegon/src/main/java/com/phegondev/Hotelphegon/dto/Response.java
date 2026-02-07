package com.phegondev.Hotelphegon.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.phegondev.Hotelphegon.entity.User;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {
    private int statusCode;
    private String message;
    private String token;
    private String role;
    private String expiraionTime;
    private String bookingConfirmationCode;

    private UserDto user;
    private RoomDto room;
    private BookingDTO booking;


    private List<UserDto> userList;
    private List<RoomDto> roomList;
    private List<BookingDTO> bookingList;

    public Response(boolean b, String loginSuccessful, String token, User user) {
    }

    public Response() {

    }
}
