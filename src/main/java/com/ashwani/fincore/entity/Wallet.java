package com.ashwani.fincore.entity;

import com.ashwani.fincore.enums.WalletStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table (name = "wallets")
public class Wallet {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "wallet_id")
    private Long walletId;

    @ManyToOne
    @JoinColumn (nullable = false, name = "user_id")
    private User user;

    private BigDecimal balance;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false)
    private WalletStatus walletStatus;

    @Column (nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Wallet(User user, BigDecimal balance, WalletStatus walletStatus, LocalDateTime createdAt) {
        this.user = user;
        this.balance = balance;
        this.walletStatus = walletStatus;
        this.createdAt = createdAt;
    }

    public Wallet() {

    }

    public Long getWalletId() {
        return walletId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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
