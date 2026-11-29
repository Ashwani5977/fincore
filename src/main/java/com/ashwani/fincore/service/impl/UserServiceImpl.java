package com.ashwani.fincore.service.impl;

import com.ashwani.fincore.dto.request.UserRequestDto;
import com.ashwani.fincore.dto.request.UserUpdateRequestDto;
import com.ashwani.fincore.dto.response.UserResponseDto;
import com.ashwani.fincore.entity.User;
import com.ashwani.fincore.enums.KycStatus;
import com.ashwani.fincore.enums.Role;
import com.ashwani.fincore.exception.UserAlreadyExistsException;
import com.ashwani.fincore.exception.UserNotFoundException;
import com.ashwani.fincore.repository.UserRepository;
import com.ashwani.fincore.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl (UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponseDto createUser(UserRequestDto requestDto) {
        boolean existsByEmail = userRepository.existsByEmail(requestDto.getEmail());
        if (existsByEmail) {
            throw new UserAlreadyExistsException(
                    "user with email : " + requestDto.getEmail() + " already exists"
            );
        }
        User user = toUser(requestDto);
        User savedUser = userRepository.save(user);
        return toResponseDto(savedUser);
    }

    @Override
    public UserResponseDto findUserById(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException(
                        "user not found with Id : " + userId
                )
        );
        return toResponseDto(user);
    }

    @Override
    public UserResponseDto findUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(
                () -> new UserNotFoundException(
                        "user not found with email : " + email
                )
        );
        return toResponseDto(user);
    }

    @Override
    public UserResponseDto updateUser(UserUpdateRequestDto requestDto, Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException(
                        "user not found with id : " + userId
                )
        );
        boolean emailAndUserIdNot = userRepository.existsByEmailAndUserIdNot(requestDto.getEmail(), userId);
        if (emailAndUserIdNot) {
            throw new UserAlreadyExistsException(
                    "user already exists with email : " + requestDto.getEmail()
            );
        }
        user.setName(requestDto.getName());
        user.setEmail(requestDto.getEmail());
        User savedUser = userRepository.save(user);
        return toResponseDto(savedUser);
    }

    @Override
    public List<UserResponseDto> readAllUsers() {
        List<User> userList = userRepository.findAll();
        return userList.
                stream().
                map(this::toResponseDto).
                toList();
    }

    @Override
    public UserResponseDto updateKycStatus(Long userId, KycStatus status) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException(
                        "user not found with id : " + userId
                )
        );
        user.setKycStatus(status);
        User savedUser = userRepository.save(user);
        return toResponseDto(savedUser);
    }
    private User toUser (UserRequestDto requestDto) {
        return new User(requestDto.getName(),
                requestDto.getEmail(),
                requestDto.getPassword(),
                Role.CUSTOMER,
                LocalDateTime.now(),
                KycStatus.PENDING);
    }
    private UserResponseDto toResponseDto (User user) {
        return new UserResponseDto(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getKycStatus(),
                user.getCreatedAt()
                );
    }
}
