package com.doconnectai.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.doconnectai.dto.request.ChangePasswordRequest;
import com.doconnectai.dto.request.UpdateProfileRequest;
import com.doconnectai.dto.response.ApiResponse;
import com.doconnectai.dto.response.UserResponse;
import com.doconnectai.entity.Role;
import com.doconnectai.entity.User;
import com.doconnectai.repository.UserRepository;
import com.doconnectai.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {


private static final Logger logger =
        LoggerFactory.getLogger(UserController.class);

private final UserService userService;
private final UserRepository userRepository;

public UserController(
        UserService userService,
        UserRepository userRepository) {

    this.userService = userService;
    this.userRepository = userRepository;
}

@GetMapping("/profile")
public ResponseEntity<UserResponse> profile(
        @RequestParam String email) {

    logger.info(
            "Fetching profile for email: {}",
            email);

    return ResponseEntity.ok(
            userService.getProfile(email));
}

@PutMapping("/profile/{userId}")
public ResponseEntity<UserResponse> updateProfile(
        @PathVariable Long userId,
        @RequestBody UpdateProfileRequest request) {

    logger.info(
            "Updating profile for user id: {}",
            userId);

    return ResponseEntity.ok(
            userService.updateProfile(
                    userId,
                    request));
}

@PutMapping("/change-password/{userId}")
public ResponseEntity<ApiResponse> changePassword(
        @PathVariable Long userId,
        @RequestBody ChangePasswordRequest request) {

    logger.info(
            "Password change request for user id: {}",
            userId);

    return ResponseEntity.ok(
            userService.changePassword(
                    userId,
                    request));
}

// =========================
// ADMIN FEATURES
// =========================

@GetMapping
public ResponseEntity<List<User>> getAllUsers() {

    logger.info(
            "Admin requested all users");

    return ResponseEntity.ok(
            userRepository.findAll());
}

@DeleteMapping("/{id}")
public ResponseEntity<String> deleteUser(
        @PathVariable Long id) {

    logger.warn(
            "Deleting user with id: {}",
            id);

    userRepository.deleteById(id);

    logger.info(
            "User deleted successfully: {}",
            id);

    return ResponseEntity.ok(
            "User Deleted Successfully");
}

@PutMapping("/{id}/role")
public ResponseEntity<String> updateRole(
        @PathVariable Long id,
        @RequestParam String role) {

    logger.info(
            "Updating role for user {} to {}",
            id,
            role);

    User user = userRepository
            .findById(id)
            .orElseThrow(() -> {
                logger.error(
                        "User not found: {}",
                        id);
                return new RuntimeException(
                        "User Not Found");
            });

    user.setRole(
            Role.valueOf(role));

    userRepository.save(user);

    logger.info(
            "Role updated successfully for user {}",
            id);

    return ResponseEntity.ok(
            "Role Updated Successfully");
}


}
