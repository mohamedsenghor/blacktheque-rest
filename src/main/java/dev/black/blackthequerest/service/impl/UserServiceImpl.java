package dev.black.blackthequerest.service.impl;

import dev.black.blackthequerest.dto.UserCreateRequestDto;
import dev.black.blackthequerest.dto.UserDto;
import dev.black.blackthequerest.dto.UserResponseDto;
import dev.black.blackthequerest.dto.UserUpdateRequestDto;
import dev.black.blackthequerest.entity.User;
import dev.black.blackthequerest.exception.EntityNotFoundException;
import dev.black.blackthequerest.mapper.UserMapper;
import dev.black.blackthequerest.repository.UserRepository;
import dev.black.blackthequerest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponseDto createUser(UserCreateRequestDto requestDto) {
        User user = userMapper.toEntity(requestDto);
        User saved = userRepository.save(user);
        return userMapper.toResponseDto(saved);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserUpdateRequestDto requestDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        userMapper.updateEntity(user, requestDto);
        User updated = userRepository.save(user);
        return userMapper.toResponseDto(updated);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public Optional<UserResponseDto> getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toResponseDto);
    }

    @Override
    public Optional<UserResponseDto> getUserByEmail(String email) {
        return userRepository.findByEmail(email).map(userMapper::toResponseDto);
    }

    @Override
    public Page<UserDto> searchUsers(String lastName, String firstName, String email, Pageable pageable) {
        // Use JPQL-based searchUsers method in repository
        Page<User> users = userRepository.searchUsers(
            (lastName == null || lastName.isEmpty()) ? null : lastName,
            (firstName == null || firstName.isEmpty()) ? null : firstName,
            (email == null || email.isEmpty()) ? null : email,
            pageable
        );
        return users.map(userMapper::toDto);
    }
}
