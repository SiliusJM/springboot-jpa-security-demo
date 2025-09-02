package com.micro.Demo.mapper;


import org.mapstruct.*;


import com.micro.Demo.persistence.entity.UserEntity;
import com.micro.Demo.service.dto.UserCreateDto;
import com.micro.Demo.service.dto.UserResponseDto;
import com.micro.Demo.service.dto.UserUpdateDto;


@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {


@Mapping(target = "id", ignore = true)
@Mapping(target = "roles", ignore = true) // roles las maneja el servicio
UserEntity toEntity(UserCreateDto dto);


@Mapping(target = "roles", expression = "java(userEntity.getRoles() == null ? java.util.List.of() : userEntity.getRoles().stream().map(r->r.getRole()).collect(java.util.stream.Collectors.toList()))")
UserResponseDto toResponse(UserEntity userEntity);


@Mapping(target = "roles", ignore = true) // roles las maneja el servicio
void updateEntityFromDto(UserUpdateDto dto, @MappingTarget UserEntity entity);
}
