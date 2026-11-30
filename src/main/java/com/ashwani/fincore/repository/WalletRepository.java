package com.ashwani.fincore.repository;

import com.ashwani.fincore.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    List<Wallet> findByUser_UserId (Long userId);
}
