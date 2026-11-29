package com.ashwani.fincore.dto.response;

import com.ashwani.fincore.enums.WalletStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class WalletResponseDto {
    private Long walletId;
    private Long userId;
    private BigDecimal balance;
    private WalletStatus walletStatus;
    private LocalDateTime createdAt;

    public WalletResponseDto(Long walletId, Long userId, BigDecimal balance, WalletStatus walletStatus, LocalDateTime createdAt) {
        this.walletId = walletId;
        this.userId = userId;
        this.balance = balance;
        this.walletStatus = walletStatus;
        this.createdAt = createdAt;
    }

    public WalletResponseDto() {

    }

    public Long getWalletId() {
        return walletId;
    }

    public void setWalletId(Long walletId) {
        this.walletId = walletId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public WalletStatus getWalletStatus() {
        return walletStatus;
    }

    public void setWalletStatus(WalletStatus walletStatus) {
        this.walletStatus = walletStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
