package com.phegondev.Hotelphegon.repo;

import com.phegondev.Hotelphegon.entity.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email); // ✅ fix here

    boolean existsByEmail(@NotBlank(message = "Email is required") String email);
}
