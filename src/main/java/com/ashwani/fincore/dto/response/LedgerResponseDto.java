package com.ashwani.fincore.dto.response;

import com.ashwani.fincore.enums.LedgerEntryType;

import java.math.BigDecimal;

public class LedgerResponseDto {
    private Long ledgerId;
    private Long transactionId;
    private Long walletId;
    private LedgerEntryType entryType;
    private BigDecimal amount;
    private BigDecimal balanceAfterEntry;

    public LedgerResponseDto(Long ledgerId, Long transactionId, Long walletId, LedgerEntryType entryType, BigDecimal amount, BigDecimal balanceAfterEntry) {
        this.ledgerId = ledgerId;
        this.transactionId = transactionId;
        this.walletId = walletId;
        this.entryType = entryType;
        this.amount = amount;
        this.balanceAfterEntry = balanceAfterEntry;
    }

    public LedgerResponseDto() {

    }

    public Long getLedgerId() {
        return ledgerId;
    }

    public void setLedgerId(Long ledgerId) {
        this.ledgerId = ledgerId;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getWalletId() {
        return walletId;
    }

    public void setWalletId(Long walletId) {
        this.walletId = walletId;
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
