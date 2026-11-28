package com.ashwani.fincore.repository;

import com.ashwani.fincore.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {

}
