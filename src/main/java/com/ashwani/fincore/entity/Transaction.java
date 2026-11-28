package com.ashwani.fincore.entity;

import com.ashwani.fincore.enums.TransactionStatus;
import com.ashwani.fincore.enums.TransactionType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table (name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "transaction_id")
    private Long transactionId;

    @Column (unique = true, nullable = false, name = "reference_number")
    private String referenceNumber;

    @ManyToOne
    @JoinColumn (name = "sender_wallet_id")
    private Wallet senderWalletId;

    @ManyToOne
    @JoinColumn (name = "receiver_wallet_id")
    private Wallet receiverWalletId;

    @Column (nullable = false)
    private BigDecimal amount;

    @Enumerated (EnumType.STRING)
    @Column (name = "transaction_type", nullable = false)
    private TransactionType transactionType;

    @Enumerated (EnumType.STRING)
    @Column (name = "transaction_status", nullable = false)
    private TransactionStatus transactionStatus;

    @Column (name = "transaction_timestamp")
    private LocalDateTime transactionTimestamp;

    public Transaction() {
    }

    public Transaction(String referenceNumber, Wallet senderWalletId, Wallet receiverWalletId, BigDecimal amount, TransactionType transactionType, TransactionStatus transactionStatus, LocalDateTime transactionTimestamp) {
        this.referenceNumber = referenceNumber;
        this.senderWalletId = senderWalletId;
        this.receiverWalletId = receiverWalletId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.transactionStatus = transactionStatus;
        this.transactionTimestamp = transactionTimestamp;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public Wallet getSenderWalletId() {
        return senderWalletId;
    }

    public void setSenderWalletId(Wallet senderWalletId) {
        this.senderWalletId = senderWalletId;
    }

    public Wallet getReceiverWalletId() {
        return receiverWalletId;
    }

    public void setReceiverWalletId(Wallet receiverWalletId) {
        this.receiverWalletId = receiverWalletId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public LocalDateTime getTransactionTimestamp() {
        return transactionTimestamp;
    }

    public void setTransactionTimestamp(LocalDateTime transactionTimestamp) {
        this.transactionTimestamp = transactionTimestamp;
    }
}
