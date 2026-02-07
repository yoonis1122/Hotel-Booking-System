package com.phegondev.Hotelphegon.service.interfac;

import com.phegondev.Hotelphegon.dto.LoginRequest;
import com.phegondev.Hotelphegon.dto.Response;
import com.phegondev.Hotelphegon.entity.User;

public interface IUserService {
    Response register(User user);
    Response login(LoginRequest loginRequest);
    Response getAllUsers();
    Response getUserBookingHistory(String userId);
    Response deleteUser(String userId);
    Response getUserById(String userId);
    Response getMyInfo(String email);
}
