package com.ashwani.fincore.repository;

import com.ashwani.fincore.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{
    List<Transaction> findBySenderWallet_WalletIdOrReceiverWallet_WalletId(
            Long senderWalletId,
            Long ReceiverWalletId
    );
    Optional<Transaction> findByReferenceNumber (String referenceNumber);
}
