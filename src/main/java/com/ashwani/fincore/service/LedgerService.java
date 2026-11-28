package com.ashwani.fincore.service;

import com.ashwani.fincore.dto.response.LedgerResponseDto;
import com.ashwani.fincore.entity.Transaction;
import com.ashwani.fincore.entity.Wallet;
import com.ashwani.fincore.enums.LedgerEntryType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface LedgerService {
    LedgerResponseDto createLedger (
            Transaction transaction,
            Wallet wallet,
            LedgerEntryType ledgerEntryType,
            BigDecimal amount,
            BigDecimal balanceAfterEntry
    );
    LedgerResponseDto getLedgerById (Long ledgerId);
    List<LedgerResponseDto> getAllLedgerByWalletId (Long walletId);
    List<LedgerResponseDto> getAllLedgerByTransaction (Long transactionId);
    List<LedgerResponseDto> getAllLedgerDataBetweenTwoDates (LocalDateTime startDateTime, LocalDateTime endDateTime, Long walletId);
}
