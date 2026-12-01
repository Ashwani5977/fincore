package com.ashwani.fincore.service.impl;

import com.ashwani.fincore.dto.response.TransactionResponseDto;
import com.ashwani.fincore.entity.Transaction;
import com.ashwani.fincore.entity.Wallet;
import com.ashwani.fincore.enums.TransactionStatus;
import com.ashwani.fincore.enums.TransactionType;
import com.ashwani.fincore.enums.WalletStatus;
import com.ashwani.fincore.exception.InsufficientBalanceException;
import com.ashwani.fincore.exception.TransactionNotFoundException;
import com.ashwani.fincore.exception.WalletNotFoundException;
import com.ashwani.fincore.repository.TransactionRepository;
import com.ashwani.fincore.repository.WalletRepository;
import com.ashwani.fincore.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;
    public TransactionServiceImpl(TransactionRepository transactionRepository, WalletRepository walletRepository) {
        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
    }

    @Transactional
    @Override
    public TransactionResponseDto deposit(Long walletId, BigDecimal amount) {
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "Can't deposit money as there is no such wallet exist"
                )
        );
        if (!wallet.getWalletStatus().equals(WalletStatus.ACTIVE)) {
            throw new IllegalStateException(
                    "Can't do deposit as wallet is not active"
            );
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepository.save(wallet);
        Transaction transaction = new Transaction(
                getReferenceNumber("DEPOSIT"),
                null,
                wallet,
                amount,
                TransactionType.DEPOSIT,
                TransactionStatus.SUCCESS,
                LocalDateTime.now()
        );
        Transaction saved = transactionRepository.save(transaction);
        return toResponseDto(saved);
    }

    @Transactional
    @Override
    public TransactionResponseDto withdraw(Long walletId, BigDecimal amount) {
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "Can't withdraw money as there is no such wallet exist"
                )
        );
        if (!wallet.getWalletStatus().equals(WalletStatus.ACTIVE)) {
            throw new IllegalStateException(
                    "Can't do withdraw as wallet is not active"
            );
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (!(wallet.getBalance().compareTo(amount) >= 0)) {
            throw new InsufficientBalanceException(
                    "Insufficient account balance"
            );
        }
        wallet.setBalance(wallet.getBalance().subtract(amount));
        walletRepository.save(wallet);
        Transaction transaction = new Transaction(
                getReferenceNumber("WITHDRAW"),
                wallet,
                null,
                amount,
                TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS,
                LocalDateTime.now()
        );
        Transaction saved = transactionRepository.save(transaction);
        return toResponseDto(saved);
    }

    @Transactional
    @Override
    public TransactionResponseDto transfer(Long senderWalletId, Long receiverWalletId, BigDecimal amount) {
        Wallet senderWallet = walletRepository.findById(senderWalletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "Sender's wallet not found with id " + senderWalletId
                )
        );
        Wallet receiverWallet = walletRepository.findById(receiverWalletId).orElseThrow(
                () -> new WalletNotFoundException(
                        "Receiver's wallet not found with id " + receiverWalletId
                )
        );
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (senderWalletId.equals(receiverWalletId)) {
            throw new IllegalArgumentException(
                    "Sender and receiver wallets cannot be the same"
            );
        }
        if (!senderWallet.getWalletStatus().equals(WalletStatus.ACTIVE)) {
            throw new IllegalStateException(
                    "Can't do transfer as sender's wallet is not active"
            );
        }
        if (!receiverWallet.getWalletStatus().equals(WalletStatus.ACTIVE)) {
            throw new IllegalStateException(
                    "Can't do transfer as receiver's wallet is not active"
            );
        }
        if (!(senderWallet.getBalance().compareTo(amount) >= 0)) {
            throw new InsufficientBalanceException(
                    "Insufficient balance in sender's account"
            );
        }
        senderWallet.setBalance(senderWallet.getBalance().subtract(amount));
        receiverWallet.setBalance(receiverWallet.getBalance().add(amount));
        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);
        Transaction transaction = new Transaction(
                getReferenceNumber("TRANSFER"),
                senderWallet,
                receiverWallet,
                amount,
                TransactionType.TRANSFER,
                TransactionStatus.SUCCESS,
                LocalDateTime.now()
        );
        Transaction saved = transactionRepository.save(transaction);
        return toResponseDto(saved);
    }

    @Override
    public TransactionResponseDto getTransactionById(Long transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId).orElseThrow(
                () -> new TransactionNotFoundException(
                        "Transaction not found with id " + transactionId
                )
        );
        return toResponseDto (transaction);
    }

    @Override
    public List<TransactionResponseDto> getAllTransactionsByWalletId(Long walletId) {
        List<Transaction> allTransactions = transactionRepository.findBySenderWallet_WalletIdOrReceiverWallet_WalletId(walletId, walletId);
        return allTransactions.
                stream().
                map(this::toResponseDto).
                toList();
    }

    @Override
    public TransactionResponseDto getTransactionByReferenceNumber(String referenceNumber) {
        Transaction transaction = transactionRepository.findByReferenceNumber(referenceNumber).orElseThrow(
                () -> new TransactionNotFoundException(
                        "Transaction not found with reference number " + referenceNumber
                )
        );
        return toResponseDto(transaction);
    }

    private TransactionResponseDto toResponseDto (Transaction transaction) {
        return new TransactionResponseDto(
                transaction.getTransactionId(),
                transaction.getReferenceNumber(),
                transaction.getSenderWallet() == null ? null : transaction.getSenderWallet().getWalletId(),
                transaction.getReceiverWallet() == null ? null : transaction.getReceiverWallet().getWalletId(),
                transaction.getAmount(),
                transaction.getTransactionType(),
                transaction.getTransactionStatus(),
                transaction.getTransactionTimestamp()
        );
    }

    private String getReferenceNumber (String type) {
        StringBuilder referenceNumber = new StringBuilder();
        if (type.equals("DEPOSIT")) {
            referenceNumber.append("DEP");
        }
        else if (type.equals("WITHDRAW")) {
            referenceNumber.append("WIT");
        }
        else {
            referenceNumber.append("TRA");
        }
        referenceNumber.append(UUID.randomUUID());
        return referenceNumber.toString();
    }
}
