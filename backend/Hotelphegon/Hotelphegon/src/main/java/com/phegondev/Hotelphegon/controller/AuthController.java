package com.phegondev.Hotelphegon.controller;

import com.phegondev.Hotelphegon.dto.LoginRequest;
import com.phegondev.Hotelphegon.dto.RegisterRequest;
import com.phegondev.Hotelphegon.dto.Response;
import com.phegondev.Hotelphegon.dto.UserDto;
import com.phegondev.Hotelphegon.entity.User;
import com.phegondev.Hotelphegon.repo.UserRepository;
import com.phegondev.Hotelphegon.utills.JWTUtills;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JWTUtills jwtUtills;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // ✅ required for encoding password

    // ✅ LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtills.generateToken(userDetails);

            User user = userRepository.findByEmail(loginRequest.getEmail()).orElse(null);

            Response response = new Response();
            response.setStatusCode(200);
            response.setMessage("Login successful");
            response.setToken(token);
            response.setRole(user.getRole());
            response.setUser(UserDto.fromEntity(user)); // Convert to UserDto

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity
                    .status(401)
                    .body("Invalid username or password");
        }
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        User newUser = new User();
        newUser.setEmail(registerRequest.getEmail());
        newUser.setName(registerRequest.getName());
        newUser.setPhoneNumber(registerRequest.getPhoneNumber());
        newUser.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        newUser.setRole(registerRequest.getRole() != null ? registerRequest.getRole() : "USER");

        userRepository.save(newUser);

        return ResponseEntity.ok("User registered successfully");
    }
}
