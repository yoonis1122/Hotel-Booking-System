package com.phegondev.Hotelphegon.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.phegondev.Hotelphegon.entity.User;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {

    private Long id;
    private String email;
    private String name;
    private String phoneNumber;
    private String role;

    private List<BookingDTO> bookings = new ArrayList<>();

    // ✅ This method is what we call fromEntity()
    public static UserDto fromEntity(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setName(user.getName());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setRole(user.getRole());

        // Optional: convert bookings too if you want to return them
        // For now, we leave this empty unless you want BookingDTO conversion

        return dto;
    }
}
