package com.micro.Demo.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.micro.Demo.enums.StatusEnum;
import com.micro.Demo.mapper.UserMapper;
import com.micro.Demo.persistence.entity.UserEntity;
import com.micro.Demo.persistence.entity.UserRoleEntity;
import com.micro.Demo.repository.UserRepository;
import com.micro.Demo.repository.UserRoleRepository;
import com.micro.Demo.service.UserService;
import com.micro.Demo.service.dto.UserCreateDto;
import com.micro.Demo.service.dto.UserResponseDto;
import com.micro.Demo.service.dto.UserUpdateDto;
import com.micro.Demo.exception.ResourceNotFoundException;
import com.micro.Demo.exception.BadRequestException;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
            UserRoleRepository userRoleRepository,
            UserMapper userMapper,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    private String normalizeRole(String role) {
        if (role == null)
            return null;
        role = role.trim();
        if (role.startsWith("ROLE_"))
            return role;
        return "ROLE_" + role;
    }

    private void validateRoles(List<String> roles) {
        if (roles == null || roles.isEmpty()) {
            throw new BadRequestException("El usuario debe tener al menos un rol asignado (USER o ADMIN).");
        }

        for (String r : roles) {
            String role = normalizeRole(r);
            if (!role.equals("ROLE_USER") && !role.equals("ROLE_ADMIN")) {
                throw new BadRequestException("Solo se permiten roles USER o ADMIN.");
            }
        }

        if (roles.size() > 1) {
            throw new BadRequestException("Un usuario no puede tener ambos roles al mismo tiempo.");
        }
    }

    @Override
    public UserResponseDto createUser(UserCreateDto dto) {
        if (dto == null)
            throw new BadRequestException("User data is required");
        if (dto.getUsername() == null || dto.getUsername().isBlank())
            throw new BadRequestException("username is required");
        if (userRepository.existsByUsername(dto.getUsername()))
            throw new BadRequestException("username already exists: " + dto.getUsername());

        // Validar roles
        validateRoles(dto.getRoles());

        // Crear usuario
        UserEntity user = userMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setDisabled(false);
        user.setStatus(StatusEnum.ACTIVE);
        userRepository.save(user);

        // Convertir roles y asignar
        List<UserRoleEntity> roles = convertToUserRoles(dto.getRoles(), user);
        userRoleRepository.saveAll(roles);
        user.setRoles(roles);
        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponseDto updateUser(String username, UserUpdateDto dto) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        // Actualiza los campos básicos (nombre, email, etc.)
        userMapper.updateEntityFromDto(dto, user);

        // Si se envían roles, validarlos y reemplazar los actuales
        if (dto.getRoles() != null) {
            validateRoles(dto.getRoles()); // Validación centralizada

            // Limpiar roles actuales y agregar los nuevos
            user.getRoles().clear();
            List<UserRoleEntity> newRoles = convertToUserRoles(dto.getRoles(), user);
            user.getRoles().addAll(newRoles);
        }

        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    // Método auxiliar reutilizable (ya usado en createUser)
    private List<UserRoleEntity> convertToUserRoles(List<String> roles, UserEntity user) {
        return roles.stream()
                .map(r -> new UserRoleEntity(normalizeRole(r), LocalDateTime.now(), user))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(String username) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
        user.setStatus(StatusEnum.INACTIVE);
        user.setDisabled(true);
        userRepository.save(user);
    }

    @Override
    public void removeUser(String username) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        // Cambiar estado
        user.setStatus(StatusEnum.REMOVED);
        user.setDisabled(true);

        // Limpiar roles (gracias a orphanRemoval = true se eliminan solos en DB)
        user.getRoles().clear();

        userRepository.save(user);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findByStatusIn(List.of(StatusEnum.ACTIVE, StatusEnum.INACTIVE))
                .stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDto getUser(String username) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
        return userMapper.toResponse(user);
    }
}
