package dev.black.blackthequerest.mapper;

import dev.black.blackthequerest.dto.UserCreateRequestDto;
import dev.black.blackthequerest.dto.UserDto;
import dev.black.blackthequerest.dto.UserResponseDto;
import dev.black.blackthequerest.dto.UserUpdateRequestDto;
import dev.black.blackthequerest.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDto toDto(User user) {
        if (user == null) return null;
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setLastName(user.getLastName());
        dto.setFirstName(user.getFirstName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public User toEntity(UserCreateRequestDto dto) {
        if (dto == null) return null;
        User user = new User();
        user.setLastName(dto.getLastName());
        user.setFirstName(dto.getFirstName());
        user.setEmail(dto.getEmail());
        return user;
    }

    public void updateEntity(User user, UserUpdateRequestDto dto) {
        if (user == null || dto == null) return;
        user.setLastName(dto.getLastName());
        user.setFirstName(dto.getFirstName());
        user.setEmail(dto.getEmail());
    }

    public UserResponseDto toResponseDto(User user) {
        if (user == null) return null;
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setLastName(user.getLastName());
        dto.setFirstName(user.getFirstName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public User fromResponseToEntity(UserResponseDto userResponseDto) {
        if (userResponseDto == null) return null;
        User user = new User();
        user.setId(userResponseDto.getId());
        user.setLastName(userResponseDto.getLastName());
        user.setFirstName(userResponseDto.getFirstName());
        user.setEmail(userResponseDto.getEmail());
        return user;
    }
}
