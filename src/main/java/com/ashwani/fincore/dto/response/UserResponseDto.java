package com.ashwani.fincore.dto.response;

import com.ashwani.fincore.enums.KycStatus;
import com.ashwani.fincore.enums.Role;

import java.time.LocalDateTime;

public class UserResponseDto {
    private Long userId;
    private String name;
    private String email;
    private Role role;
    private KycStatus kycStatus;
    private LocalDateTime createdAt;

    public UserResponseDto(Long userId, String name, String email, Role role, KycStatus kycStatus, LocalDateTime createdAt) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.kycStatus = kycStatus;
        this.createdAt = createdAt;
    }

    public UserResponseDto() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public KycStatus getKycStatus() {
        return kycStatus;
    }

    public void setKycStatus(KycStatus kycStatus) {
        this.kycStatus = kycStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
