package com.phegondev.Hotelphegon.controller;

import com.phegondev.Hotelphegon.dto.Response;
import com.phegondev.Hotelphegon.dto.UserDto;
import com.phegondev.Hotelphegon.entity.User;
import com.phegondev.Hotelphegon.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    // ✅ Logged-in user views their own profile
    @GetMapping("/user")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<?> getMyInfo(@AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        Response response = new Response();
        response.setStatusCode(200);
        response.setMessage("User profile loaded");
        response.setUser(UserDto.fromEntity(user));

        return ResponseEntity.ok(response);
    }
}
