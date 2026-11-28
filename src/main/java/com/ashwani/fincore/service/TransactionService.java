package com.ashwani.fincore.service;

import com.ashwani.fincore.dto.response.TransactionResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionService {
    TransactionResponseDto deposit (Long walletId, BigDecimal amount);
    TransactionResponseDto withdraw (Long walletId, BigDecimal amount);
    TransactionResponseDto transfer (Long senderWalletId, Long receiverWalletId, BigDecimal amount);
    TransactionResponseDto getTransactionById (Long transactionId);
    List<TransactionResponseDto> getAllTransactionsByWalletId (Long walletId);
    TransactionResponseDto getTransactionByReferenceNumber (String referenceNumber);
}
