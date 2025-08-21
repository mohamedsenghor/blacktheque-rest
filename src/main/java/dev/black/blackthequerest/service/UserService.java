package dev.black.blackthequerest.service;

import dev.black.blackthequerest.dto.UserCreateRequestDto;
import dev.black.blackthequerest.dto.UserDto;
import dev.black.blackthequerest.dto.UserResponseDto;
import dev.black.blackthequerest.dto.UserUpdateRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {
    UserResponseDto createUser(UserCreateRequestDto requestDto);
    UserResponseDto updateUser(Long id, UserUpdateRequestDto requestDto);
    void deleteUser(Long id);
    Optional<UserResponseDto> getUserById(Long id);
    Optional<UserResponseDto> getUserByEmail(String email);
    Page<UserDto> searchUsers(String lastName, String firstName, String email, Pageable pageable);
}
