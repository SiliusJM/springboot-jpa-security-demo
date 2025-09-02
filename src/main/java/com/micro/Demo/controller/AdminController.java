package com.micro.Demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.micro.Demo.service.UserService;
import com.micro.Demo.service.dto.ApiResponse;
import com.micro.Demo.service.dto.UserCreateDto;
import com.micro.Demo.service.dto.UserResponseDto;
import com.micro.Demo.service.dto.UserUpdateDto;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public ResponseEntity<ApiResponse<UserResponseDto>> createUser(@RequestBody UserCreateDto dto) {
        return ResponseEntity.ok(ApiResponse.ok(userService.createUser(dto)));
    }

    @PutMapping("/users/{username}")
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUser(
            @PathVariable String username,
            @RequestBody UserUpdateDto dto) {
        UserResponseDto updated = userService.updateUser(username, dto);
        return ResponseEntity.ok(ApiResponse.ok(updated));
    }

    @DeleteMapping("/users/{username}")
    public ResponseEntity<ApiResponse<Void>> inactivateUser(@PathVariable String username) {
        userService.deleteUser(username);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @DeleteMapping("/users/{username}/remove")
    public ResponseEntity<ApiResponse<Void>> removeUser(@PathVariable String username) {
        userService.removeUser(username);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.ok(userService.getAllUsers()));
    }
}
