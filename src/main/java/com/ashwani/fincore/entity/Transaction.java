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
    private Wallet senderWallet;

    @ManyToOne
    @JoinColumn (name = "receiver_wallet_id")
    private Wallet receiverWallet;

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

    public Transaction(String referenceNumber, Wallet senderWallet, Wallet receiverWallet, BigDecimal amount, TransactionType transactionType, TransactionStatus transactionStatus, LocalDateTime transactionTimestamp) {
        this.referenceNumber = referenceNumber;
        this.senderWallet = senderWallet;
        this.receiverWallet = receiverWallet;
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

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Wallet getSenderWallet() {
        return senderWallet;
    }

    public void setSenderWallet(Wallet senderWallet) {
        this.senderWallet = senderWallet;
    }

    public Wallet getReceiverWallet() {
        return receiverWallet;
    }

    public void setReceiverWallet(Wallet receiverWallet) {
        this.receiverWallet = receiverWallet;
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
