package com.ashwani.fincore.service;

import com.ashwani.fincore.dto.request.UserRequestDto;
import com.ashwani.fincore.dto.request.UserUpdateRequestDto;
import com.ashwani.fincore.dto.response.UserResponseDto;
import com.ashwani.fincore.enums.KycStatus;

import java.util.List;

public interface UserService {
    UserResponseDto createUser (UserRequestDto requestDto);
    UserResponseDto findUserById (Long userId);
    UserResponseDto findUserByEmail (String email);
    UserResponseDto updateUser (UserUpdateRequestDto requestDto, Long userId);
    List<UserResponseDto> readAllUsers ();
    UserResponseDto updateKycStatus (Long userId, KycStatus status);
}
