package com.ashwani.fincore.dto.request;

public class WalletRequestDto {
    private Long userId;

    public WalletRequestDto(Long userId) {
        this.userId = userId;
    }

    public WalletRequestDto() {

    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
