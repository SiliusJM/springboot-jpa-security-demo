package com.micro.Demo.service;


import java.util.List;


import com.micro.Demo.service.dto.UserCreateDto;
import com.micro.Demo.service.dto.UserResponseDto;
import com.micro.Demo.service.dto.UserUpdateDto;


public interface UserService {
UserResponseDto createUser(UserCreateDto dto);
UserResponseDto updateUser(String username, UserUpdateDto dto);
void deleteUser(String username); // INACTIVE
void removeUser(String username); // REMOVED
UserResponseDto getUser(String username);
List<UserResponseDto> getAllUsers();
}
