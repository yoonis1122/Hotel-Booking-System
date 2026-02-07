package com.phegondev.Hotelphegon.utills;

import com.phegondev.Hotelphegon.dto.BookingDTO;
import com.phegondev.Hotelphegon.dto.RoomDto;
import com.phegondev.Hotelphegon.dto.UserDto;
import com.phegondev.Hotelphegon.entity.Booking;
import com.phegondev.Hotelphegon.entity.Room;
import com.phegondev.Hotelphegon.entity.User;

import java.security.SecureRandom;
import java.util.List;
import java.util.stream.Collectors;

public class Utils {
    private static final String ALPHANUMERIC_STRING = "ABCDEFGHIGKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom secureRandom = new SecureRandom();
    private static String generateRandomConfirmationCode(int length) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int randomIndex = secureRandom.nextInt(ALPHANUMERIC_STRING.length());
            char randomChar = ALPHANUMERIC_STRING.charAt(randomIndex);
            stringBuilder.append(randomChar);
        }
        return stringBuilder.toString();
    }

    public static UserDto  mapUserEntityToUserDTo(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setPhoneNumber(user.getPhoneNumber());
        userDto.setRole(user.getRole());
        return userDto;

    }
    public static RoomDto mapRoomEntityToRoomDto(Room room) {
        RoomDto roomDto = new RoomDto();
        roomDto.setId(room.getId());
        roomDto.setRoomTye(room.getRoomType());
        roomDto.setRoomPrice(room.getRoomPrice());
        roomDto.setRoomPhotoUrl(room.getRoomPhotoUrl());
        roomDto.setRoomDescription(room.getRoomDescription());
        return roomDto;
    }
    public static BookingDTO mapBookingEntityToBookingDTO(Booking booking) {
        BookingDTO bookingDto = new BookingDTO();
        bookingDto.setId(booking.getId());
        bookingDto.setCheckInDate(booking.getCheckInDate());
        bookingDto.setCheckOutDate(booking.getCheckOutDate());
        bookingDto.setNumOfChildren(booking.getNumofChildren());
        bookingDto.setNumOfAdults(booking.getNumOfAdults());
        bookingDto.setTotalNumOfGuest(booking.getTotalNumOfGuest());
        bookingDto.setBookingConfirmationCode(booking.getBookingConfirmationCode());
        return bookingDto;
    }

    public static RoomDto mapRoomEntityToRoomDtoPlusBookings(Room room) {
        RoomDto roomDto = new RoomDto();
        roomDto.setId(room.getId());
        roomDto.setRoomTye(room.getRoomType());
        roomDto.setRoomPrice(room.getRoomPrice());
        roomDto.setRoomPhotoUrl(room.getRoomPhotoUrl());
        roomDto.setRoomDescription(room.getRoomDescription());

        if (room.getBookings() != null) {
            roomDto.setBookings(room.getBookings().stream().map(Utils::mapBookingEntityToBookingDTO).collect(Collectors.toList()));
        }


        return roomDto;

    }
    public static BookingDTO mapBookingEntityToBookingDTOplusBookedRooms(Booking booking, boolean mapUser) {
        BookingDTO bookingDto = new BookingDTO();
        bookingDto.setId(booking.getId());
        bookingDto.setCheckInDate(booking.getCheckInDate());
        bookingDto.setCheckOutDate(booking.getCheckOutDate());
        bookingDto.setNumOfChildren(booking.getNumofChildren());
        bookingDto.setNumOfAdults(booking.getNumOfAdults());
        bookingDto.setTotalNumOfGuest(booking.getTotalNumOfGuest());
        bookingDto.setBookingConfirmationCode(booking.getBookingConfirmationCode());

        if (mapUser) {
            bookingDto.setUser(Utils.mapUserEntityToUserDTo(booking.getUser()));
        }

        if (booking.getRoom() != null) {

            RoomDto roomDto = new RoomDto();
            roomDto.setId(booking.getRoom().getId());
            roomDto.setRoomTye(booking.getRoom().getRoomType());
            roomDto.setRoomPrice(booking.getRoom().getRoomPrice());
            roomDto.setRoomPhotoUrl(booking.getRoom().getRoomPhotoUrl());
            roomDto.setRoomDescription(booking.getRoom().getRoomDescription());

        }
        return bookingDto;

    }
   public static UserDto mapUserEntityToUserDtoPlusBookingsAndRooms(User user) {
       UserDto userDto = new UserDto();
       userDto.setId(user.getId());
       userDto.setName(user.getName());
       userDto.setEmail(user.getEmail());
       userDto.setPhoneNumber(user.getPhoneNumber());
       userDto.setRole(user.getRole());

       if (!user.getBookings().isEmpty()) {
           userDto.setBookings(user.getBookings().stream().map(booking -> mapBookingEntityToBookingDTOplusBookedRooms(booking, false)).collect(Collectors.toList()));
       }
       return userDto;
   }
   public static List<UserDto> mapUserListEntityToUserListDto(List<User> userList) {
        return userList.stream().map(Utils::mapUserEntityToUserDTo).collect(Collectors.toList());
   }

    public static List<RoomDto> mapRoomListEntityToRoomListDto(List<Room> roomList) {
        return roomList.stream().map(Utils::mapRoomEntityToRoomDto).collect(Collectors.toList());
    }
    public static List<BookingDTO> mapBookingListEntityToBookingListDto(List<Booking> bookingList) {
        return bookingList.stream().map(Utils::mapBookingEntityToBookingDTO).collect(Collectors.toList());
    }

}
