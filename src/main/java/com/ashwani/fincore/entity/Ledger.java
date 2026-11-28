package com.ashwani.fincore.entity;

import com.ashwani.fincore.enums.LedgerEntryType;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table (name = "ledger")
public class Ledger {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "ledger_id")
    private Long ledgerId;

    @ManyToOne
    @JoinColumn (name = "transaction_id", nullable = false)
    private Transaction transaction;

    @ManyToOne
    @JoinColumn (name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Enumerated (EnumType.STRING)
    @Column (name = "entry_type")
    private LedgerEntryType entryType;

    @Column (nullable = false)
    private BigDecimal amount;

    @Column (name = "balance_after_entry", nullable = false)
    private BigDecimal balanceAfterEntry;

    public Ledger(Transaction transaction, Wallet wallet, LedgerEntryType entryType, BigDecimal amount, BigDecimal balanceAfterEntry) {
        this.transaction = transaction;
        this.wallet = wallet;
        this.entryType = entryType;
        this.amount = amount;
        this.balanceAfterEntry = balanceAfterEntry;
    }

    public Ledger() {
    }

    public Long getLedgerId() {
        return ledgerId;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    public LedgerEntryType getEntryType() {
        return entryType;
    }

    public void setEntryType(LedgerEntryType entryType) {
        this.entryType = entryType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getBalanceAfterEntry() {
        return balanceAfterEntry;
    }

    public void setBalanceAfterEntry(BigDecimal balanceAfterEntry) {
        this.balanceAfterEntry = balanceAfterEntry;
    }
}
